package com.goneworlds.core.agora.lobbyselector.join;

import com.goneworlds.core.agora.lobbyselector.LobbySelectorEntry;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.core.common.server.ServerId;
import com.goneworlds.proto.astraeus.server.lobby.selector.LobbySelectorJoinRequest;
import com.goneworlds.proto.astraeus.server.lobby.selector.LobbySelectorServiceGrpc;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.title.Title;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 28/05/2025
 */

public class LobbySelectorJoinEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(LobbySelectorJoinEventListener.class);

    private final String serverId;
    private final TaskService taskService;
    private final GrpcService grpcService;
    private final MenuService menuService;
    private final LobbySelectorServiceGrpc.LobbySelectorServiceBlockingStub blockingStub;

    @Inject
    public LobbySelectorJoinEventListener(
            @ServerId String serverId,
            TaskService taskService,
            GrpcService grpcService,
            MenuService menuService,
            LobbySelectorServiceGrpc.LobbySelectorServiceBlockingStub blockingStub
    ) {
        this.serverId = serverId;
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.menuService = menuService;
        this.blockingStub = blockingStub;
    }

    @EventHandler
    public void onJoin(LobbySelectorJoinEvent event) {
        Player player = event.getPlayer();
        LobbySelectorEntry entry = event.getEntry();

        this.menuService.closeMenu(player);

        if (this.serverId.equals(entry.getServerId())) {
            player.showTitle(Title.title(
                    Component.text("ERROR", NamedTextColor.RED, TextDecoration.BOLD),
                    Component.text("You are already in this lobby!", NamedTextColor.RED),
                    Title.Times.times(
                            Duration.ofMillis(1),
                            Duration.ofSeconds(5),
                            Duration.ofMillis(1)
                    ))
            );
            return;
        }

        LobbySelectorJoinRequest request = LobbySelectorJoinRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .setServerId(entry.getServerId())
                .build();

        this.grpcService.run(() -> this.blockingStub.lobbySelectorJoin(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "Failed to join lobby {} for player {}",
                                entry.getServerName(),
                                player.getName(),
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> player.sendMessage(Component.text("Joining lobby...", NamedTextColor.GREEN));
                        case ERROR -> {
                            switch (response.getError().getErrorCase()) {
                                case LOBBY_IS_FULL -> player.showTitle(Title.title(
                                        Component.text("ERROR", NamedTextColor.RED, TextDecoration.BOLD),
                                        Component.text("Lobby", NamedTextColor.RED)
                                                .append(Component.space())
                                                .append(Component.text(entry.getServerName(), NamedTextColor.GRAY))
                                                .append(Component.space())
                                                .append(Component.text("is full!", NamedTextColor.RED)),
                                        Title.Times.times(
                                                Duration.ofMillis(1),
                                                Duration.ofSeconds(5),
                                                Duration.ofMillis(1)
                                        )));
                                case LOBBY_NO_LONGER_EXISTS -> player.showTitle(Title.title(
                                        Component.text("ERROR", NamedTextColor.RED, TextDecoration.BOLD),
                                        Component.text("Lobby", NamedTextColor.RED)
                                                .append(Component.space())
                                                .append(Component.text(entry.getServerName(), NamedTextColor.GRAY))
                                                .append(Component.space())
                                                .append(Component.text("no longer exists!", NamedTextColor.RED)),
                                        Title.Times.times(
                                                Duration.ofMillis(1),
                                                Duration.ofSeconds(5),
                                                Duration.ofMillis(1)
                                        )));
                                case ERROR_NOT_SET -> player.showTitle(Title.title(
                                        Component.text("ERROR", NamedTextColor.RED, TextDecoration.BOLD),
                                        Component.text("Failed to join lobby", NamedTextColor.RED),
                                        Title.Times.times(Duration.ofMillis(1), Duration.ofSeconds(5), Duration.ofMillis(1))
                                ));
                            }
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "Received RESPONSE_NOT_SET when joining lobby {} for player {}",
                                    entry.getServerName(),
                                    player.getName()
                            );
                            player.showTitle(Title.title(
                                    Component.text("ERROR", NamedTextColor.RED, TextDecoration.BOLD),
                                    Component.text("Failed to join lobby", NamedTextColor.RED),
                                    Title.Times.times(Duration.ofMillis(1), Duration.ofSeconds(5), Duration.ofMillis(1))
                            ));
                        }
                    }
                }).execute());
    }
}

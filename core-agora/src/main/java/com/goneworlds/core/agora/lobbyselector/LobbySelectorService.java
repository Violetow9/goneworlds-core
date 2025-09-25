package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.core.common.server.ServerId;
import com.google.common.collect.ImmutableList;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.title.Title;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;
import java.util.Collection;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 (Paquito) on 10/05/2024
 */

public class LobbySelectorService {
    private final String serverId;
    private final PluginManager pluginManager;
    private final TaskService taskService;
    private final GrpcService grpcService;
    private final MenuService menuService;
    private final LobbySelectorRepository lobbySelectorRepository;
    private final LobbySelectorJoinStrategy lobbySelectorJoinStrategy;

    @Inject
    public LobbySelectorService(
            @ServerId String serverId,
            PluginManager pluginManager,
            TaskService taskService,
            GrpcService grpcService,
            MenuService menuService,
            LobbySelectorRepository lobbySelectorRepository,
            LobbySelectorJoinStrategy lobbySelectorJoinStrategy
    ) {
        this.serverId = serverId;
        this.pluginManager = pluginManager;
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.menuService = menuService;
        this.lobbySelectorRepository = lobbySelectorRepository;
        this.lobbySelectorJoinStrategy = lobbySelectorJoinStrategy;
    }

    public @NotNull Collection<LobbySelectorEntry> getLobbies() {
        return ImmutableList.copyOf(this.lobbySelectorRepository.findAll());
    }

    public void playerJoinLobby(@NotNull Player player, @NotNull LobbySelectorEntry lobbySelectorEntry) {
        this.menuService.closeMenu(player);

        String lobbyServerId = lobbySelectorEntry.getServerId();
        if (this.serverId.equals(lobbyServerId)) {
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

        UUID playerId = player.getUniqueId();

        this.grpcService.run(() -> this.lobbySelectorJoinStrategy.joinLobby(playerId, lobbyServerId))
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> LobbySelectorJoinResult.INTERNAL_ERROR)
                .thenAccept(lobbySelectorJoinResult ->
                        this.taskService.newSyncTask(() -> {
                            if (!player.isConnected()) {
                                return;
                            }

                            this.pluginManager.callEvent(new LobbySelectorJoinEvent(
                                    player,
                                    lobbySelectorEntry,
                                    lobbySelectorJoinResult)
                            );
                        }).execute()
                );
    }
}

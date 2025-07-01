package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.agora.heroselection.HeroSelectionBinding;
import com.goneworlds.core.bukkit.player.PlayerPendingService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinRequest;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinResponse;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import io.grpc.StatusRuntimeException;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionJoinService {
    private static final Logger LOGGER = LoggerFactory.getLogger(HeroSelectionJoinService.class);

    private final PluginManager pluginManager;
    private final TaskService taskService;
    private final PlayerPendingService playerPendingService;
    private final ExecutorService executorService;
    private final HeroSelectionJoinMapper heroSelectionJoinMapper;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub heroSelectionServiceBlockingStub;

    @Inject
    public HeroSelectionJoinService(
            PluginManager pluginManager,
            TaskService taskService,
            PlayerPendingService playerPendingService,
            @HeroSelectionBinding ExecutorService executorService,
            HeroSelectionJoinMapper heroSelectionJoinMapper,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub heroSelectionServiceBlockingStub
    ) {
        this.pluginManager = pluginManager;
        this.taskService = taskService;
        this.playerPendingService = playerPendingService;
        this.executorService = executorService;
        this.heroSelectionJoinMapper = heroSelectionJoinMapper;
        this.heroSelectionServiceBlockingStub = heroSelectionServiceBlockingStub;
    }

    public void playerJoinHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();
        this.playerPendingService.addPending(playerId);

        player.sendActionBar(Component.text(
                "Opening hero selection...",
                NamedTextColor.YELLOW
        ));

        JoinRequest request = JoinRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        this.executorService.submit(() -> {
            JoinResponse response = null;
            try {
                response = this.heroSelectionServiceBlockingStub.join(request);
            } catch (StatusRuntimeException e) {
                LOGGER.error("Failed to join hero selection for player {}: {}", player.getName(), e.getMessage(), e);
                this.taskService.newSyncTask(() -> {
                    this.playerPendingService.removePending(playerId);
                    this.pluginManager.callEvent(new HeroSelectionJoinFailEvent(
                            player, HeroSelectionJoinFailReason.INTERNAL_ERROR)
                    );
                }).execute();
            }

            this.taskService.newSyncTask(() -> {
                this.playerPendingService.removePending(playerId);

                if (!player.isConnected()) {
                    return;
                }

                switch (response.getResponseCase()) {
                    case JOINED -> {
                        JoinResponse.Joined joined = response.getJoined();
                        try {
                            HeroSelection heroSelection = this.heroSelectionJoinMapper.fromProto(playerId, joined);
                            this.pluginManager.callEvent(new HeroSelectionJoinEvent(
                                    player,
                                    heroSelection)
                            );
                        } catch (Exception e) {
                            throw new IllegalArgumentException("Failed to map hero selection join response", e);
                        }
                    }
                    case NOT_GROUP_LEADER -> this.pluginManager.callEvent(new HeroSelectionJoinFailEvent(
                            player,
                            HeroSelectionJoinFailReason.PLAYER_NOT_GROUP_LEADER)
                    );
                    case RESPONSE_NOT_SET -> throw new IllegalStateException("Response not set");
                }
            }).execute();
        });

        this.grpcService.run(() -> this.heroSelectionServiceBlockingStub.join(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    LOGGER.error(throwable.getMessage(), throwable);
                    return JoinResponse.newBuilder().build();
                })
                .thenAccept(joinResponse -> this.taskService.newSyncTask(() -> {
                    this.playerPendingService.removePending(playerId);

                    if (!player.isConnected()) {
                        return;
                    }

                    switch (joinResponse.getResponseCase()) {
                        case JOINED -> {
                            JoinResponse.Joined joined = joinResponse.getJoined();
                            try {
                                HeroSelection heroSelection = this.heroSelectionJoinMapper.fromProto(playerId, joined);
                                this.pluginManager.callEvent(new HeroSelectionJoinEvent(
                                        player,
                                        heroSelection)
                                );
                            } catch (Exception e) {
                                throw new IllegalArgumentException("Failed to map hero selection join response", e);
                            }
                        }
                        case NOT_GROUP_LEADER -> this.pluginManager.callEvent(new HeroSelectionJoinFailEvent(
                                player,
                                HeroSelectionJoinFailReason.PLAYER_NOT_GROUP_LEADER)
                        );
                        case RESPONSE_NOT_SET -> throw new IllegalStateException("Response not set");
                    }
                }).execute())
                .exceptionally(throwable -> {
                    LOGGER.error("Failed to join hero selection for player {}: {}", player.getName(), throwable.getMessage(), throwable);
                    player.sendMessage(Component.text(
                            "Failed to join hero selection. Please try again later.",
                            NamedTextColor.RED
                    ));
                    return null;
                });
    }

    public void leaderJoinHeroSelection(
            @NotNull Player player,
            @NotNull HeroSelection heroSelection
    ) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(heroSelection);
        Preconditions.checkArgument(player.isConnected());

        this.pluginManager.callEvent(
                new HeroSelectionJoinEvent(
                        player,
                        heroSelection
                )
        );
    }
}

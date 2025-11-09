package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerProfileRepository;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionLeaveRequest;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class LeaveService {
    private static final Logger LOGGER = LoggerFactory.getLogger(LeaveService.class);

    private final PluginManager pluginManager;
    private final TaskService taskService;
    private final GrpcService grpcService;
    private final PlayerProfileRepository playerProfileRepository;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub;

    @Inject
    public LeaveService(
            PluginManager pluginManager,
            TaskService taskService,
            GrpcService grpcService,
            PlayerProfileRepository playerProfileRepository,
            HeroSelectionRepository heroSelectionRepository,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub
    ) {
        this.pluginManager = pluginManager;
        this.taskService = taskService;
        this.playerProfileRepository = playerProfileRepository;
        this.grpcService = grpcService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.blockingStub = blockingStub;
    }

    public void leaveHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        PlayerProfile profile = this.playerProfileRepository.getById(player.getUniqueId()).orElseThrow();

        this.heroSelectionRepository.getByPlayerId(profile.id()).orElseThrow(() -> {
            LOGGER.warn(
                    "Player {} tried to leave hero selection, but is not in a hero selection",
                    profile.id()
            );
            return new IllegalStateException("Player is not in a hero selection");
        });

        HeroSelectionLeaveRequest request = HeroSelectionLeaveRequest.newBuilder()
                .setPlayerId(profile.id().toString())
                .build();

        this.grpcService.run(() -> this.blockingStub.heroSelectionLeave(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error("Error while leaving hero selection for player {}", profile.id(), throwable);
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.pluginManager.callEvent(new LeaveEvent(player, profile, profile));
                        case ERROR -> {
                            switch (response.getError().getErrorCase()) {
                                case NOT_IN_HERO_SELECTION -> LOGGER.warn(
                                        "Received not in hero selection error while leaving hero selection for player {}",
                                        profile.id()
                                );
                                case ERROR_NOT_SET -> LOGGER.warn(
                                        "Player {} received not set error while leaving hero selection",
                                        profile.id());
                                default ->
                                        LOGGER.warn("Unexpected error while leaving hero selection for player {}", profile.id());
                            }
                        }
                        case RESPONSE_NOT_SET -> LOGGER.error(
                                "Received response not set while leaving hero selection for player {}",
                                profile.id()
                        );
                    }
                }).execute());
    }
}

package com.goneworlds.core.agora.heroselection.clear;

import com.goneworlds.core.agora.heroselection.*;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionClearRequest;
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
 * Created by Violetow9 on 9/28/25
 */

public class ClearService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ClearService.class);

    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final GrpcService grpcService;
    private final HeroSelectionMessageSender heroSelectionMessageSender;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub;

    @Inject
    public ClearService(
            TaskService taskService,
            PluginManager pluginManager,
            GrpcService grpcService,
            HeroSelectionMessageSender heroSelectionMessageSender,
            HeroSelectionRepository heroSelectionRepository,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
        this.grpcService = grpcService;
        this.heroSelectionMessageSender = heroSelectionMessageSender;
        this.heroSelectionRepository = heroSelectionRepository;
        this.blockingStub = blockingStub;
    }

    public void clear(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        HeroSelection heroSelection = this.heroSelectionRepository
                .getByPlayerId(player.getUniqueId())
                .orElse(null);

        if (heroSelection == null) {
            LOGGER.warn("Player {} is not in a hero selection to clear", player.getUniqueId());
            return;
        }

        HeroSelectionClearRequest request = HeroSelectionClearRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .build();

        this.grpcService.run(() -> this.blockingStub.heroSelectionClear(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "Failed to send hero selection clear for player {}: {}",
                                player.getUniqueId(),
                                throwable.getMessage()
                        );
                        this.heroSelectionMessageSender.sendMessage(
                                player,
                                new HeroSelectionInternalErrorMessage()
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.pluginManager.callEvent(new MemberClearEvent(
                                player,
                                player.getUniqueId()
                        ));
                        case ERROR -> {
                            HeroSelectionMessage message = switch (response.getError().getErrorCase()) {
                                case NOT_IN_HERO_SELECTION -> new HeroSelectionNotInMessage();
                                case ERROR_NOT_SET -> new HeroSelectionInternalErrorMessage();
                            };
                            this.heroSelectionMessageSender.sendMessage(player, message);
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "Hero selection clear response not set for player {}",
                                    player.getUniqueId()
                            );
                            this.heroSelectionMessageSender.sendMessage(
                                    player,
                                    new HeroSelectionInternalErrorMessage()
                            );
                        }
                    }
                }).execute());
    }
}

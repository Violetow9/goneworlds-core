package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.agora.heroselection.*;
import com.goneworlds.core.bukkit.menu.MenuService;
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

    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final GrpcService grpcService;
    private final MenuService menuService;
    private final HeroSelectionMessageSender heroSelectionMessageSender;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub;

    @Inject
    public LeaveService(
            TaskService taskService,
            PluginManager pluginManager,
            GrpcService grpcService,
            MenuService menuService,
            HeroSelectionMessageSender heroSelectionMessageSender,
            HeroSelectionRepository heroSelectionRepository,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
        this.grpcService = grpcService;
        this.menuService = menuService;
        this.heroSelectionMessageSender = heroSelectionMessageSender;
        this.heroSelectionRepository = heroSelectionRepository;
        this.blockingStub = blockingStub;
    }

    public void leaveHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        this.menuService.closeMenu(player);
        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());

        HeroSelectionLeaveRequest request = HeroSelectionLeaveRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .build();

        this.grpcService.run(() -> this.blockingStub.heroSelectionLeave(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error("Error while leaving hero selection for player {}", player.getUniqueId(), throwable);
                        this.heroSelectionMessageSender.sendMessage(
                                player,
                                new HeroSelectionInternalErrorMessage()
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.pluginManager.callEvent(new LeaveEvent(
                                player,
                                player.getName()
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
                                    "Received response not set error while leaving hero selection for player {}",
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

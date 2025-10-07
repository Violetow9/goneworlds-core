package com.goneworlds.agora.heroselection.join;

import com.goneworlds.agora.heroselection.*;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.goneworlds.core.bukkit.player.PlayerPendingService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionJoinRequest;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class JoinService {
    private static final Logger LOGGER = LoggerFactory.getLogger(JoinService.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final MenuService menuService;
    private final PlayerPendingService playerPendingService;
    private final HeroSelectionMessageSender heroSelectionMessageSender;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub;
    private final JoinMenuOpener joinMenuOpener;
    private final JoinMapper joinMapper;

    @Inject
    public JoinService(
            TaskService taskService,
            GrpcService grpcService,
            MenuService menuService,
            PlayerPendingService playerPendingService,
            HeroSelectionMessageSender heroSelectionMessageSender,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub,
            JoinMenuOpener joinMenuOpener,
            JoinMapper joinMapper
    ) {
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.menuService = menuService;
        this.playerPendingService = playerPendingService;
        this.heroSelectionMessageSender = heroSelectionMessageSender;
        this.blockingStub = blockingStub;
        this.joinMenuOpener = joinMenuOpener;
        this.joinMapper = joinMapper;
    }

    public void joinHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();
        this.playerPendingService.addPending(playerId);

        HeroSelectionJoinRequest request = HeroSelectionJoinRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        this.grpcService.run(() -> this.blockingStub.heroSelectionJoin(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    this.playerPendingService.removePending(playerId);

                    if (throwable != null) {
                        LOGGER.error(
                                "Error while trying to join hero selection for player {}: {}",
                                player.getName(),
                                throwable.getMessage()
                        );
                        this.heroSelectionMessageSender.sendMessage(
                                player,
                                new HeroSelectionInternalErrorMessage()
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> {
                            HeroSelectionQueueEntry queueEntry = this.joinMapper.fromProto(response.getSuccess());
                            this.joinMenuOpener.openMenu(player, queueEntry);
                        }
                        case ERROR -> {
                            this.menuService.closeMenu(player);
                            HeroSelectionMessage message = switch (response.getError().getErrorCase()) {
                                case NOT_GROUP_LEADER -> new HeroSelectionNotGroupLeaderMessage();
                                case ERROR_NOT_SET -> new HeroSelectionInternalErrorMessage();
                            };
                            this.heroSelectionMessageSender.sendMessage(player, message);
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "Received empty response while trying to join hero selection for player {}",
                                    player.getName()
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

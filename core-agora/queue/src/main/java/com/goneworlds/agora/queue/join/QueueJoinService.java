package com.goneworlds.agora.queue.join;

import com.goneworlds.agora.queue.QueueInternalErrorMessage;
import com.goneworlds.agora.queue.QueueMessageSender;
import com.goneworlds.agora.queue.QueueRepository;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.queue.JoinRequest;
import com.goneworlds.proto.astraeus.matchmaking.lobby.queue.QueueServiceGrpc;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 12/16/24
 */

public class QueueJoinService {
    private static final Logger LOGGER = LoggerFactory.getLogger(QueueJoinService.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final HotbarService hotbarService;
    private final QueueRepository queueRepository;
    private final QueueMessageSender queueMessageSender;
    private final QueueServiceGrpc.QueueServiceBlockingStub blockingStub;

    @Inject
    public QueueJoinService(
            TaskService taskService,
            GrpcService grpcService,
            HotbarService hotbarService,
            QueueRepository queueRepository,
            QueueMessageSender queueMessageSender,
            QueueServiceGrpc.QueueServiceBlockingStub blockingStub
    ) {
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.hotbarService = hotbarService;
        this.queueRepository = queueRepository;
        this.queueMessageSender = queueMessageSender;
        this.blockingStub = blockingStub;
    }

    public void playerJoinQueue(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());
        UUID playerId = player.getUniqueId();

        this.hotbarService.removeHotbar(player);

        JoinRequest request = JoinRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        this.grpcService.run(() -> this.blockingStub.join(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was joining the queue",
                                playerId,
                                throwable
                        );
                        this.queueMessageSender.sendMessage(
                                player,
                                new QueueInternalErrorMessage()
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> {

                        }
                        case ERROR_IN_SELECTION -> {

                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error("Received RESPONSE_NOT_SET from queue service for player {}", playerId);
                            this.queueMessageSender.sendMessage(
                                    player,
                                    new QueueInternalErrorMessage()
                            );
                        }
                    }
                }).execute());
    }
}

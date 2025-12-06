package com.goneworlds.agora.queue.leave;

import com.goneworlds.agora.queue.QueueInternalErrorMessage;
import com.goneworlds.agora.queue.QueueMessageSender;
import com.goneworlds.core.bukkit.lock.InteractionLocker;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.queue.QueueLeaveRequest;
import com.goneworlds.proto.astraeus.matchmaking.lobby.queue.QueueServiceGrpc;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 12/16/24
 */

@Singleton
public class LeaveService {
    private static final Logger LOGGER = LoggerFactory.getLogger(LeaveService.class);

    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final GrpcService grpcService;
    private final InteractionLocker interactionLocker;
    private final QueueMessageSender queueMessageSender;
    private final QueueServiceGrpc.QueueServiceBlockingStub blockingStub;

    @Inject
    public LeaveService(
            TaskService taskService,
            PluginManager pluginManager,
            GrpcService grpcService,
            InteractionLocker interactionLocker,
            QueueMessageSender queueMessageSender,
            QueueServiceGrpc.QueueServiceBlockingStub blockingStub
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
        this.grpcService = grpcService;
        this.interactionLocker = interactionLocker;
        this.queueMessageSender = queueMessageSender;
        this.blockingStub = blockingStub;
    }

    public void leaveQueue(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        if (!this.interactionLocker.tryLock(player)) {
            return;
        }

        UUID playerId = player.getUniqueId();

        this.grpcService.run(() -> this.blockingStub.queueLeave(QueueLeaveRequest.newBuilder()
                        .setPlayerId(playerId.toString())
                        .build()))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.warn(
                                "An error occurred while leaving the queue for player: {}",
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
                        case SUCCESS -> this.pluginManager.callEvent(new LeaveEvent(
                                player,
                                playerId,
                                player.getName())
                        );
                        case ERROR -> {
                            LOGGER.error("Received ERROR from queue leave for player {}", playerId);
                            this.queueMessageSender.sendMessage(
                                    player,
                                    new QueueInternalErrorMessage()
                            );
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error("Received RESPONSE_NOT_SET from queue leave for player {}", playerId);
                            this.queueMessageSender.sendMessage(
                                    player,
                                    new QueueInternalErrorMessage()
                            );
                        }
                    }
                }).execute());
    }
}

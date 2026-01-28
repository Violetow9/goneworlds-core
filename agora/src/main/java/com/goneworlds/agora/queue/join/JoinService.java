package com.goneworlds.agora.queue.join;

import com.goneworlds.agora.queue.QueueEntry;
import com.goneworlds.agora.queue.QueueEntryMapper;
import com.goneworlds.agora.queue.QueueInternalErrorMessage;
import com.goneworlds.agora.queue.QueueMessageSender;
import com.goneworlds.core.bukkit.lock.InteractionLocker;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.queue.QueueJoinRequest;
import com.goneworlds.proto.queue.QueueServiceGrpc;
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
public class JoinService {
    private static final Logger LOGGER = LoggerFactory.getLogger(JoinService.class);

    private final PluginManager pluginManager;
    private final TaskService taskService;
    private final GrpcService grpcService;
    private final InteractionLocker interactionLocker;
    private final QueueMessageSender queueMessageSender;
    private final QueueServiceGrpc.QueueServiceBlockingStub blockingStub;
    private final QueueEntryMapper queueEntryMapper;

    @Inject
    public JoinService(
            PluginManager pluginManager,
            TaskService taskService,
            GrpcService grpcService,
            InteractionLocker interactionLocker,
            QueueMessageSender queueMessageSender,
            QueueServiceGrpc.QueueServiceBlockingStub blockingStub,
            QueueEntryMapper queueEntryMapper
    ) {
        this.pluginManager = pluginManager;
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.interactionLocker = interactionLocker;
        this.queueMessageSender = queueMessageSender;
        this.blockingStub = blockingStub;
        this.queueEntryMapper = queueEntryMapper;
    }

    public void playerJoinQueue(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());
        UUID playerId = player.getUniqueId();

        if (!this.interactionLocker.tryLock(player)) {
            return;
        }

        this.grpcService.run(() -> this.blockingStub.queueJoin(QueueJoinRequest.newBuilder()
                        .setPlayerId(playerId.toString())
                        .build()))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    this.interactionLocker.unlock(player);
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
                            QueueEntry entry = this.queueEntryMapper.fromProto(response.getSuccess().getEntry());
                            this.pluginManager.callEvent(new JoinEvent(player, entry));
                        }
                        case ERROR -> {
                            LOGGER.error(
                                    "Received ERROR from queue service for player {}: {}",
                                    playerId,
                                    response.getError()
                            );
                            this.queueMessageSender.sendMessage(
                                    player,
                                    new QueueInternalErrorMessage()
                            );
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

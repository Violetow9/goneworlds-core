package com.goneworlds.agora.common.matchfound;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.matchmaking.MatchFoundExpiredMessage;
import com.google.inject.Inject;
import com.google.protobuf.InvalidProtocolBufferException;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 28/05/2025
 */

public class MatchFoundFailedRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final MatchService matchService;

    @Inject
    public MatchFoundFailedRabbitConsumer(
            TaskService taskService,
            MatchService matchService
    ) {
        this.taskService = taskService;
        this.matchService = matchService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MatchFoundExpiredMessage matchFoundExpiredMessage;
        try {
            matchFoundExpiredMessage = MatchFoundExpiredMessage.parseFrom(message.body());
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            UUID playerId = UUID.fromString(matchFoundExpiredMessage.getPlayerId());
            this.matchService.matchFoundExpire(playerId);
        }).execute();
    }
}

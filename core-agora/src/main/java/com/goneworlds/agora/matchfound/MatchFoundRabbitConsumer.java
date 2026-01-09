package com.goneworlds.agora.matchfound;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.queue.MatchFoundMessage;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.protobuf.InvalidProtocolBufferException;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 09/01/2025
 */

@Singleton
public class MatchFoundRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final MatchService matchService;

    @Inject
    public MatchFoundRabbitConsumer(
            TaskService taskService,
            MatchService matchService
    ) {
        this.taskService = taskService;
        this.matchService = matchService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MatchFoundMessage matchFoundMessage;
        try {
            matchFoundMessage = MatchFoundMessage.parseFrom(message.body());
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            UUID playerId = UUID.fromString(matchFoundMessage.getPlayerId());
            this.matchService.playerFoundMatch(playerId);
        }).execute();
    }
}

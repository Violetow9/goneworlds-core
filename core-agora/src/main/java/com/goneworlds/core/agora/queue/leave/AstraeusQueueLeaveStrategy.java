package com.goneworlds.core.agora.queue.leave;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.matchmaking.lobby.queue.LeaveMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 12/16/24
 */

public class AstraeusQueueLeaveStrategy implements QueueLeaveStrategy {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusQueueLeaveStrategy(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public @NotNull CompletableFuture<Void> queueLeave(@NotNull UUID playerId) {
        LeaveMessage leaveMessage = LeaveMessage.newBuilder()
                .setPlayerId(playerId.toString())
                .build();
        
        return this.rabbitPublisher.publishMessage(
                "",
                "leave_queue",
                leaveMessage.toByteArray()
        );
    }
}

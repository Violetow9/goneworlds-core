package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.group.LeaveRequest;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 1/14/25
 */

public class AstraeusGroupLeaveStrategy implements GroupLeaveStrategy {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusGroupLeaveStrategy(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public @NotNull CompletableFuture<Void> leave(@NotNull UUID playerId) {
        LeaveRequest request = LeaveRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();
        return this.rabbitPublisher.publishMessage(
                "",
                "group_member_leave",
                request.toByteArray()
        );
    }
}

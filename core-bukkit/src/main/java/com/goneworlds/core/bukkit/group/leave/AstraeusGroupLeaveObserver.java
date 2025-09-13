package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.group.LeaveRequest;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 1/14/25
 */

public class AstraeusGroupLeaveObserver implements GroupLeaveObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(AstraeusGroupLeaveObserver.class);

    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusGroupLeaveObserver(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public void onLeave(@NotNull UUID playerId) {
        LeaveRequest request = LeaveRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();
        this.rabbitPublisher.publishMessage("", "group_member_leave", request.toByteArray())
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    LOGGER.error(
                            "An error occurred while trying to send a group leave request for player {}",
                            playerId,
                            throwable
                    );
                    return null;
                });
    }
}

package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.group.MemberKick;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class AstraeusGroupKickObserver implements GroupKickObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(AstraeusGroupKickObserver.class);

    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusGroupKickObserver(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public void onKick(@NotNull UUID playerId, @NotNull UUID targetId) {
        MemberKick kick = MemberKick.newBuilder()
                .setSenderId(playerId.toString())
                .setTargetId(targetId.toString())
                .build();

        this.rabbitPublisher.publishMessage("", "group_member_kick", kick.toByteArray())
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    LOGGER.error(
                            "An error occurred while trying to kick member {} from the group for player {}",
                            targetId,
                            playerId,
                            throwable
                    );
                    return null;
                });
    }
}

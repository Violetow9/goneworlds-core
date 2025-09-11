package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.group.KickRequest;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class AstraeusGroupKickStrategy implements GroupKickStrategy {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusGroupKickStrategy(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public @NotNull CompletableFuture<Void> playerKickMember(@NotNull UUID playerId, @NotNull String targetName) {
        KickRequest request = KickRequest.newBuilder()
                .setSenderId(playerId.toString())
                .setTargetName(targetName)
                .build();

        return this.rabbitPublisher.publishMessage(
                "",
                "group_member_kick",
                request.toByteArray()
        );
    }
}

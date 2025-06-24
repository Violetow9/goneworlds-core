package com.goneworlds.core.hermes.player.join;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.player.ServerJoinMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class AstraeusPlayerServerJoinStrategy implements PlayerServerJoinStrategy {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusPlayerServerJoinStrategy(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public void onPlayerServerJoin(@NotNull UUID playerId, @NotNull String serverId) {
        ServerJoinMessage serverJoinMessage = ServerJoinMessage.newBuilder()
                .setPlayerId(playerId.toString())
                .setBukkitServerId(serverId)
                .build();
        this.rabbitPublisher.publishMessage(
                "",
                "player_bukkit_server_join",
                serverJoinMessage.toByteArray()
        );
    }
}

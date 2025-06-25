package com.goneworlds.core.hermes.player.join;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.player.ServerJoinMessage;
import com.google.inject.Inject;
import com.velocitypowered.api.proxy.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class PlayerServerJoinService {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public PlayerServerJoinService(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    public void playerJoinServer(@NotNull Player player, @NotNull String serverId) {
        ServerJoinMessage serverJoinMessage = ServerJoinMessage.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .setBukkitServerId(serverId)
                .build();
        
        this.rabbitPublisher.publishMessage(
                "",
                "player_bukkit_server_join",
                serverJoinMessage.toByteArray()
        );
    }
}

package com.goneworlds.core.daemon.phase.ending;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.game.SendPlayersToLobbyServerMessage;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 on 10/01/2026
 */

@Singleton
public class AstraeusEndingLobbyTeleporter implements EndingLobbyTeleporter {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusEndingLobbyTeleporter(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public void teleportPlayersToLobby(@NotNull Set<UUID> playerIds) {
        SendPlayersToLobbyServerMessage sendPlayersToLobbyServerMessage = SendPlayersToLobbyServerMessage
                .newBuilder()
                .addAllPlayerIds(playerIds.stream().map(UUID::toString).toList())
                .build();
        this.rabbitPublisher.publishMessage(
                "",
                "send_players_to_lobby_server",
                sendPlayersToLobbyServerMessage.toByteArray()
        );
    }
}

package com.goneworlds.core.hermes.server.send;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.proxy.BroadcastServerSendPlayerMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class BroadcastServerSendPlayerRabbitConsumer implements RabbitMessageConsumer {
    private final ServerSendPlayerService serverSendPlayerService;

    @Inject
    public BroadcastServerSendPlayerRabbitConsumer(ServerSendPlayerService serverSendPlayerService) {
        this.serverSendPlayerService = serverSendPlayerService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        BroadcastServerSendPlayerMessage broadcastServerSendPlayerMessage;
        try {
            broadcastServerSendPlayerMessage = BroadcastServerSendPlayerMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        Map<String, List<String>> serverIdToPlayerIds = broadcastServerSendPlayerMessage.getEntriesList().stream()
                .collect(Collectors.groupingBy(
                        BroadcastServerSendPlayerMessage.Entry::getServerId,
                        Collectors.mapping(BroadcastServerSendPlayerMessage.Entry::getPlayerId, Collectors.toList()))
                );

        serverIdToPlayerIds.forEach((serverId, playerIds) -> {
            List<UUID> playerUUIDs = playerIds.stream().map(UUID::fromString).toList();
            this.serverSendPlayerService.sendPlayersToServer(playerUUIDs, serverId);
        });
    }
}

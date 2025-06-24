package com.goneworlds.core.hermes.server.send;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.proxy.ServerSendPlayerMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class ServerSendPlayerRabbitConsumer implements RabbitMessageConsumer {
    private final ServerSendPlayerService serverSendPlayerService;

    @Inject
    public ServerSendPlayerRabbitConsumer(ServerSendPlayerService serverSendPlayerService) {
        this.serverSendPlayerService = serverSendPlayerService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        ServerSendPlayerMessage serverSendPlayerMessage;
        try {
            serverSendPlayerMessage = ServerSendPlayerMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.serverSendPlayerService.sendPlayersToServer(
                serverSendPlayerMessage.getPlayerIdsList().stream().map(UUID::fromString).toList(),
                serverSendPlayerMessage.getServerId()
        );
    }
}

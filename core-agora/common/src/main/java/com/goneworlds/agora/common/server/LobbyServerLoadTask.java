package com.goneworlds.agora.common.server;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.core.common.server.ServerId;
import com.goneworlds.proto.astraeus.server.lobby.LoadedMessage;
import com.google.inject.Inject;

/**
 * Created by Violetow9 on 01/12/2024
 */

public class LobbyServerLoadTask implements PostLoadTask {
    private final String serverId;
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public LobbyServerLoadTask(
            @ServerId String serverId,
            AstraeusRabbitPublisher rabbitPublisher
    ) {
        this.serverId = serverId;
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public void run() {
        LoadedMessage loadedMessage = LoadedMessage.newBuilder()
                .setId(this.serverId)
                .build();
        this.rabbitPublisher.publishMessage(
                "",
                "lobby_load",
                loadedMessage.toByteArray()
        );
    }
}

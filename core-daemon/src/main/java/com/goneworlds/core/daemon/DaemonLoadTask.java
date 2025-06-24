package com.goneworlds.core.daemon;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.core.common.server.ServerId;
import com.goneworlds.proto.astraeus.server.game.LoadedMessage;
import com.google.inject.Inject;

/**
 * Created by Violetow9 on 16/01/2025
 */

public class DaemonLoadTask implements PostLoadTask {
    private final String serverId;
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public DaemonLoadTask(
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
        this.rabbitPublisher.publishMessage("", "game_load", loadedMessage.toByteArray());
    }
}

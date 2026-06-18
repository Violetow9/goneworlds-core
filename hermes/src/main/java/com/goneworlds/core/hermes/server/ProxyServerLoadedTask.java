package com.goneworlds.core.hermes.server;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.core.common.server.ServerId;
import com.goneworlds.proto.astraeus.server.proxy.LoadedMessage;
import com.google.inject.Inject;

/**
 * Created by Violetow9 on 01/12/2024
 */

public class ProxyServerLoadedTask implements PostLoadTask {
    private final String serverId;
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public ProxyServerLoadedTask(
            @ServerId String serverId,
            AstraeusRabbitPublisher rabbitPublisher
    ) {
        this.serverId = serverId;
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public void run() {
        LoadedMessage loadedMessage = LoadedMessage.newBuilder().setId(this.serverId).build();
        this.rabbitPublisher.publishMessage(
                "",
                "proxy_load",
                loadedMessage.toByteArray()
        );
    }
}

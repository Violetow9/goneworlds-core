package com.goneworlds.core.hermes.server.playercount;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.proxy.GlobalPlayerCountUpdatedEvent;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/01/2025
 */

public class UpdateGlobalPlayerCountRabbitConsumer implements RabbitMessageConsumer {
    private final GlobalPlayerCountService globalPlayerCountService;

    @Inject
    public UpdateGlobalPlayerCountRabbitConsumer(GlobalPlayerCountService globalPlayerCountService) {
        this.globalPlayerCountService = globalPlayerCountService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        GlobalPlayerCountUpdatedEvent event;
        try {
            event = GlobalPlayerCountUpdatedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.globalPlayerCountService.maximumPlayerCount(
                event.getMax()
        );
        this.globalPlayerCountService.playerCount(
                event.getCount()
        );
    }
}

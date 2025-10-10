package com.goneworlds.agora.common.rabbit;

import com.goneworlds.core.common.rabbitmq.RabbitChannelHandler;
import com.goneworlds.core.common.rabbitmq.RabbitConfig;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessageController;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitDeliverCallback;
import com.google.inject.Inject;
import com.rabbitmq.client.CancelCallback;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.DeliverCallback;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * Created by Violetow9 on 16/01/2025
 */

public class LobbyRabbitConsumerChannelHandler implements RabbitChannelHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(LobbyRabbitConsumerChannelHandler.class);

    private final RabbitConfig rabbitConfig;
    private final CancelCallback cancelCallback;
    private final IncomingMessageController incomingMessageController;

    @Inject
    public LobbyRabbitConsumerChannelHandler(RabbitConfig rabbitConfig,
                                             CancelCallback cancelCallback,
                                             IncomingMessageController incomingMessageController) {
        this.rabbitConfig = rabbitConfig;
        this.cancelCallback = cancelCallback;
        this.incomingMessageController = incomingMessageController;
    }

    @Override
    public void onCreation(@NotNull Channel channel) throws IOException {
        DeliverCallback deliverCallback = new RabbitDeliverCallback(this.incomingMessageController, channel);

        String appIdQueue = channel.queueDeclare(this.rabbitConfig.appId(), false, false, false, null).getQueue();
        LOGGER.info("Declared queue {}", appIdQueue);

        channel.queueBind(appIdQueue, "lobbies", "");
        LOGGER.info("Bound queue {} to exchange lobbies", appIdQueue);

        channel.basicConsume(appIdQueue, false, deliverCallback, this.cancelCallback);

        channel.addShutdownListener(cause -> {
            try {
                onDeletion(channel);
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        });
    }

    @Override
    public void onDeletion(@NotNull Channel channel) throws IOException {
        channel.queueDelete(this.rabbitConfig.appId(), false, false);
    }
}

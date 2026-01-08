package com.goneworlds.core.common.rabbitmq.consumer;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * Created by Violetow9 (Paquito) on 10/04/2024
 */

@Singleton
public class IncomingMessageController {
    private static final Logger LOGGER = LoggerFactory.getLogger(IncomingMessageController.class);

    private final Map<String, RabbitMessageConsumer> handlerMap;

    @Inject
    public IncomingMessageController(Map<String, RabbitMessageConsumer> handlerMap) {
        this.handlerMap = handlerMap;
    }

    public void consume(@NotNull IncomingMessage incomingMessage) throws IncomingMessageConsumeException {
        LOGGER.info("Received message from appId of type: {} {}", incomingMessage.appId(), incomingMessage.type());

        RabbitMessageConsumer consumer = this.handlerMap.get(incomingMessage.type());
        if (consumer == null) {
            throw new IncomingMessageConsumeException("Could not find a handler for type: " + incomingMessage.type());
        }

        try {
            consumer.consumeMessage(incomingMessage);
        } catch (Exception e) {
            throw new IncomingMessageConsumeException(e);
        }
    }
}

package com.goneworlds.core.common.rabbitmq.consumer;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.DeliverCallback;
import com.rabbitmq.client.Delivery;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Map;

/**
 * Created by Violetow9 (Paquito) on 26/04/2024
 */

@RequiredArgsConstructor
public class RabbitDeliverCallback implements DeliverCallback {
    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitDeliverCallback.class);
    private static final String MESSAGE_TYPE_KEY = "messageType";

    private final IncomingMessageController incomingMessageController;
    private final Channel channel;

    @Override
    public void handle(String consumerTag, Delivery message) {
        if (message == null) {
            LOGGER.error("Message is null");
            return;
        }

        if (message.getProperties() == null) {
            LOGGER.error("Message properties are null");
            return;
        }

        if (message.getProperties().getHeaders() == null) {
            LOGGER.error("Message headers are null");
            return;
        }

        Map<String, Object> headers = message.getProperties().getHeaders();
        if (!headers.containsKey(MESSAGE_TYPE_KEY)) {
            LOGGER.error("Could not find message type in headers for message {}", message);
            return;
        }

        LOGGER.info("Processing message with headers: {}", headers);

        String messageType = headers.get(MESSAGE_TYPE_KEY).toString();

        IncomingMessage incomingMessage = IncomingMessage.of(message.getProperties().getAppId(), messageType, message.getBody());
        boolean successfullyConsumed = false;
        try {
            this.incomingMessageController.consume(incomingMessage);
            successfullyConsumed = true;
        } catch (IncomingMessageConsumeException e) {
            LOGGER.error("Failed to consume message", e);
        }

        try {
            if (successfullyConsumed) {
                this.channel.basicAck(message.getEnvelope().getDeliveryTag(), false);
            } else {
                this.channel.basicNack(message.getEnvelope().getDeliveryTag(), false, false);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to ack/nack the message", e);
        }
    }
}

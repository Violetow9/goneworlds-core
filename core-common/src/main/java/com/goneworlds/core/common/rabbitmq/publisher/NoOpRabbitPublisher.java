package com.goneworlds.core.common.rabbitmq.publisher;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CompletableFuture;

/**
 * No-op RabbitPublisher for development mode.
 * Logs messages instead of sending them to RabbitMQ.
 */

@Singleton
public class NoOpRabbitPublisher implements RabbitPublisher {
    private static final Logger LOGGER = LoggerFactory.getLogger(NoOpRabbitPublisher.class);

    @Override
    public @NotNull CompletableFuture<Void> publishMessage(
            @NotNull String exchange,
            @NotNull String queue,
            @NotNull String type,
            byte[] body
    ) {
        LOGGER.info("[DEV] Would publish message - exchange: {}, queue: {}, type: {}, bodyLength: {}",
                exchange, queue, type, body.length);
        return CompletableFuture.completedFuture(null);
    }
}

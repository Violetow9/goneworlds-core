package com.goneworlds.core.common.rabbitmq.publisher;

import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 12/3/24
 */

public class AstraeusRabbitPublisher {
    private static final String ASTRAEUS_ROUTING_KEY = "astraeus";

    private final RabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusRabbitPublisher(RabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    public @NotNull CompletableFuture<Void> publishMessage(@NotNull String exchange,
                                                           @NotNull String type,
                                                           byte[] body) {
        return this.rabbitPublisher.publishMessage(exchange, ASTRAEUS_ROUTING_KEY, type, body);
    }

    public @NotNull CompletableFuture<Void> publishMessage(@NotNull String exchange,
                                                           @NotNull String type,
                                                           @NotNull String body) {
        return this.rabbitPublisher.publishMessage(exchange, ASTRAEUS_ROUTING_KEY, type, body);
    }
}

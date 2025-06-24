package com.goneworlds.core.common.rabbitmq.publisher;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 (Paquito) on 10/04/2024
 */

public interface RabbitPublisher {
    @NotNull
    CompletableFuture<Void> publishMessage(@NotNull String exchange, @NotNull String queue, @NotNull String type, byte[] body);

    default @NotNull CompletableFuture<Void> publishMessage(@NotNull String exchange, @NotNull String queue, @NotNull String type, @NotNull String body) {
        return publishMessage(exchange, queue, type, body.getBytes());
    }
}
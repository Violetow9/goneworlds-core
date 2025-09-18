package com.goneworlds.core.common.rabbitmq.consumer;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 26/04/2024
 */

public interface RabbitMessageConsumer {
    void consumeMessage(@NotNull IncomingMessage message) throws IllegalArgumentException;
}

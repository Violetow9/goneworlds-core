package com.goneworlds.core.common.rabbitmq;

import com.rabbitmq.client.Channel;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 (Paquito) on 18/03/2024
 */

public interface RabbitChannelPool {
    @NotNull CompletableFuture<Channel> borrowChannel();

    void returnChannel(@NotNull Channel channel) throws IllegalArgumentException;

    void removeChannel(@NotNull Channel channel);

    int size();

    void shutdown();
}

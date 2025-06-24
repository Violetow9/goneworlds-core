package com.goneworlds.core.common.rabbitmq.publisher;

import com.goneworlds.core.common.rabbitmq.RabbitChannelPool;
import com.goneworlds.core.common.rabbitmq.RabbitConfig;
import com.goneworlds.core.common.rabbitmq.RabbitConnection;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * Created by Violetow9 (Paquito) on 10/04/2024
 */

public class ChannelPoolBasedRabbitPublisher implements RabbitPublisher {
    private static final Logger LOGGER = LoggerFactory.getLogger(ChannelPoolBasedRabbitPublisher.class);

    private final RabbitConfig rabbitConfig;
    private final RabbitChannelPool channelPool;
    private final RabbitConnection rabbitConnection;
    private final ThreadPoolExecutor threadPoolExecutor;

    @Inject
    public ChannelPoolBasedRabbitPublisher(RabbitConfig rabbitConfig,
                                           @RabbitPublisherBinding RabbitChannelPool channelPool,
                                           @RabbitPublisherBinding RabbitConnection rabbitConnection,
                                           @RabbitPublisherBinding ThreadPoolExecutor threadPoolExecutor) {
        this.rabbitConfig = rabbitConfig;
        this.channelPool = channelPool;
        this.rabbitConnection = rabbitConnection;
        this.threadPoolExecutor = threadPoolExecutor;
    }

    @Override
    public @NotNull CompletableFuture<Void> publishMessage(@NotNull String exchange, @NotNull String queue, @NotNull String type, byte[] body) {
        Preconditions.checkNotNull(exchange, "Exchange cannot be null");
        Preconditions.checkNotNull(queue, "Queue cannot be null");
        Preconditions.checkNotNull(type, "Type cannot be null");
        Preconditions.checkNotNull(body, "Body cannot be null");

        AMQP.BasicProperties properties = new AMQP.BasicProperties.Builder()
                .appId(this.rabbitConfig.appId())
                .headers(Map.of("messageType", type))
                .build();

        return this.channelPool.borrowChannel().thenCompose(channel -> CompletableFuture.runAsync(() -> {
            try {
                channel.basicPublish(exchange, queue, properties, body);
                LOGGER.info("Published message to exchange: {}, queue: {}, type: {}", exchange, queue, type);
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }, this.threadPoolExecutor).handle((result, throwable) -> {
            if (throwable == null) {
                channelPool.returnChannel(channel);
                return null;
            }

            if (channel == null) {
                LOGGER.error("Could not publish message, channel is null");
                return null;
            }

            try {
                channel.close();
            } catch (Exception closeEx) {
                LOGGER.warn("Error while closing the broken channel", closeEx);
            }

            try {
                Channel newChannel = rabbitConnection.createChannel();
                channelPool.returnChannel(newChannel);
            } catch (IOException createEx) {
                LOGGER.error("Failed to create new channel after publish error", createEx);
            }
            return null;
        }));
    }
}

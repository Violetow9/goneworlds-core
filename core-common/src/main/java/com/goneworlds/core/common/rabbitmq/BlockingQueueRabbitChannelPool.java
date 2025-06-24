package com.goneworlds.core.common.rabbitmq;

import com.rabbitmq.client.AlreadyClosedException;
import com.rabbitmq.client.Channel;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 (Paquito) on 10/04/2024
 */

@RequiredArgsConstructor
public class BlockingQueueRabbitChannelPool implements RabbitChannelPool {
    private static final Logger LOGGER = LoggerFactory.getLogger(BlockingQueueRabbitChannelPool.class);

    private final RabbitChannelHandler rabbitChannelHandler;
    private final ThreadPoolExecutor threadPoolExecutor;
    private final int poolSize;
    private final BlockingQueue<Channel> pool;

    @Override
    public @NotNull CompletableFuture<Channel> borrowChannel() {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return this.pool.poll(5, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Failed to borrow a channel", e);
            }
        }, this.threadPoolExecutor);
    }

    @Override
    public void returnChannel(@NotNull Channel channel) throws IllegalArgumentException {
        if (!channel.isOpen()) {
            throw new IllegalArgumentException("Channel is closed");
        }

        if (!this.pool.offer(channel)) {
            throw new IllegalArgumentException("Failed to return channel to pool");
        }
    }

    @Override
    public void removeChannel(@NotNull Channel channel) {
        if (!this.pool.remove(channel)) {
            LOGGER.warn("Channel {} not found in the pool", channel.getChannelNumber());
        }
    }

    @Override
    public int size() {
        return this.poolSize;
    }

    @Override
    public void shutdown() {
        for (Channel channel : this.pool) {
            try {
                int channelNumber = channel.getChannelNumber();
                LOGGER.info("Closing channel {}...", channelNumber);
                this.rabbitChannelHandler.onDeletion(channel);
                channel.close();
                LOGGER.info("Channel {} closed", channelNumber);
            } catch (AlreadyClosedException e) {
                LOGGER.info("Channel already closed, it's fine");
            } catch (Exception e) {
                LOGGER.error("Failed to close channel", e);
            } finally {
                this.pool.remove(channel);
            }
        }
    }
}

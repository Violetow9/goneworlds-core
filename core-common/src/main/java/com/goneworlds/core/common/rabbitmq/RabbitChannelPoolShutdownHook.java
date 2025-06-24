package com.goneworlds.core.common.rabbitmq;

import com.goneworlds.core.common.shutdownhook.ShutdownHook;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 1/15/25
 */

@RequiredArgsConstructor
public class RabbitChannelPoolShutdownHook implements ShutdownHook {
    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitChannelPoolShutdownHook.class);

    private final RabbitChannelPool channelPool;

    @Override
    public void run() {
        LOGGER.info("Shutting down RabbitMQ channel pool");
        this.channelPool.shutdown();
        LOGGER.info("RabbitMQ channel pool shutdown completed");
    }
}

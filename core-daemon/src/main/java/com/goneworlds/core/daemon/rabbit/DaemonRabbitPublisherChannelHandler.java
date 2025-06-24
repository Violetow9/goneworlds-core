package com.goneworlds.core.daemon.rabbit;

import com.goneworlds.core.common.rabbitmq.RabbitChannelHandler;
import com.rabbitmq.client.Channel;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;

/**
 * Created by Violetow9 on 16/01/2025
 */

public class DaemonRabbitPublisherChannelHandler implements RabbitChannelHandler {

    @Override
    public void onCreation(@NotNull Channel channel) throws IOException {
        // Do nothing
    }

    @Override
    public void onDeletion(@NotNull Channel channel) throws IOException {
        // Do nothing
    }
}

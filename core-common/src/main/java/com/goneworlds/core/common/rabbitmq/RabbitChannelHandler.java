package com.goneworlds.core.common.rabbitmq;

import com.rabbitmq.client.Channel;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;

/**
 * Created by Violetow9 on 1/16/25
 */

public interface RabbitChannelHandler {
    void onCreation(@NotNull Channel channel) throws IOException;

    void onDeletion(@NotNull Channel channel) throws IOException;
}

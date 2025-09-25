package com.goneworlds.core.common.rabbitmq;

/**
 * Created by Violetow9 on 16/01/2025
 */

public record RabbitClientConfig(
        boolean automaticRecoveryEnabled,
        int networkRecoveryInterval,
        int connectionTimeout,
        int requestedHeartbeat,
        int maxChannelPoolSize
) {
}

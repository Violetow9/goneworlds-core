package com.goneworlds.core.common.rabbitmq;

/**
 * Created by Violetow9 (Paquito) on 31/07/2023
 */

public record RabbitConnectionConfig(boolean automaticRecoveryEnabled,
                                     int networkRecoveryInterval,
                                     int connectionTimeout,
                                     int requestedHeartbeat,
                                     int maxChannelPoolSize) {
}

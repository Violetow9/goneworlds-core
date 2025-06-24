package com.goneworlds.core.common.rabbitmq;

/**
 * Created by Violetow9 on 16/01/2025
 */

public record RabbitThreadingConfig(int corePoolSize, int maximumPoolSize, long keepAliveTime, int workQueueSize) {
}

package com.goneworlds.core.common.grpc.client;

/**
 * Created by Violetow9 on 18/01/2025
 */

public record GrpcClientThreadPoolConfig(
        int corePoolSize,
        int maximumPoolSize,
        long keepAliveTime,
        int workQueueSize
) {
}

package com.goneworlds.core.common.grpc.client;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public record GrpcClientConfig(@NotNull GrpcClientConnectionConfig connectionConfig,
                               @NotNull GrpcClientThreadPoolConfig threadPoolConfig) {
}

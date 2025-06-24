package com.goneworlds.core.common.grpc.client;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public record GrpcClientConnectionConfig(@NotNull String address,
                                         @NotNull String apiKey,
                                         boolean usePlainText,
                                         boolean enableRetry,
                                         @NotNull String loadBalancingPolicy,
                                         int retryMaxAttempts,
                                         @NotNull String retryInitialBackoff,
                                         @NotNull String retryMaxBackoff,
                                         int retryBackoffMultiplier,
                                         @NotNull String[] retryableStatusCodes) {
}

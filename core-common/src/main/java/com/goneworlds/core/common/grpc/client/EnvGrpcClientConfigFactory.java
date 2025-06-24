package com.goneworlds.core.common.grpc.client;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class EnvGrpcClientConfigFactory implements GrpcClientConfigFactory {

    @Override
    public @NotNull GrpcClientConfig createConfig() {
        return new GrpcClientConfig(createConnectionConfig(), createThreadPoolConfig());
    }

    private @NotNull GrpcClientConnectionConfig createConnectionConfig() {
        String address = System.getenv("GRPC_CLIENT_ADDRESS");
        String apiKey = System.getenv("GRPC_CLIENT_API_KEY");
        boolean usePlainText = Boolean.parseBoolean(System.getenv("GRPC_CLIENT_USE_PLAIN_TEXT"));
        boolean enableRetry = Boolean.parseBoolean(System.getenv("GRPC_CLIENT_ENABLE_RETRY"));
        String loadBalancingPolicy = System.getenv("GRPC_CLIENT_LOAD_BALANCING_POLICY");
        int retryMaxAttempts = Integer.parseInt(System.getenv("GRPC_CLIENT_RETRY_MAX_ATTEMPTS"));
        String retryInitialBackoff = System.getenv("GRPC_CLIENT_RETRY_INITIAL_BACKOFF");
        String retryMaxBackoff = System.getenv("GRPC_CLIENT_RETRY_MAX_BACKOFF");
        int retryBackoffMultiplier = Integer.parseInt(System.getenv("GRPC_CLIENT_RETRY_BACKOFF_MULTIPLIER"));
        String[] retryableStatusCodes = System.getenv("GRPC_CLIENT_RETRYABLE_STATUS_CODES").split(",");

        return new GrpcClientConnectionConfig(
                address,
                apiKey,
                usePlainText,
                enableRetry,
                loadBalancingPolicy,
                retryMaxAttempts,
                retryInitialBackoff,
                retryMaxBackoff,
                retryBackoffMultiplier,
                retryableStatusCodes
        );
    }

    private @NotNull GrpcClientThreadPoolConfig createThreadPoolConfig() {
        int corePoolSize = Integer.parseInt(System.getenv("GRPC_CLIENT_THREAD_POOL_CORE_SIZE"));
        int maxPoolSize = Integer.parseInt(System.getenv("GRPC_CLIENT_THREAD_POOL_MAX_SIZE"));
        int keepAliveTime = Integer.parseInt(System.getenv("GRPC_CLIENT_THREAD_POOL_KEEP_ALIVE_TIME"));
        int workQueueSize = Integer.parseInt(System.getenv("GRPC_CLIENT_THREAD_POOL_WORK_QUEUE_SIZE"));

        return new GrpcClientThreadPoolConfig(corePoolSize, maxPoolSize, keepAliveTime, workQueueSize);
    }
}

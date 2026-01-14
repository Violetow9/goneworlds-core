package com.goneworlds.core.common.grpc;

import com.goneworlds.core.common.shutdownhook.ShutdownHook;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import io.grpc.Channel;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/**
 * Created by Violetow9 (Paquito) on 01/04/2024
 */

public class GrpcModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GrpcFactory.class);
        bind(GrpcService.class);

        Multibinder.newSetBinder(binder(), ShutdownHook.class)
                .addBinding()
                .to(GrpcShutdownHook.class);
    }

    @Provides
    @Singleton
    public GrpcConfig provideGrpcConfig() {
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

        return new GrpcConfig(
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

    @Provides
    @Singleton
    @GrpcBinding
    public ThreadFactory provideGrpcThreadFactory() {
        return Thread.ofVirtual().name("core-grpc-virtual", 0).factory();
    }

    @Provides
    @Singleton
    @GrpcBinding
    public ExecutorService provideExecutorService(@GrpcBinding ThreadFactory threadFactory) {
        return Executors.newThreadPerTaskExecutor(threadFactory);
    }

    @Provides
    @Singleton
    public Channel channel(GrpcFactory grpcFactory, GrpcConfig clientConfig) {
        return grpcFactory.newChannel(clientConfig);
    }
}

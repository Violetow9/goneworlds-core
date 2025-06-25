package com.goneworlds.core.common.grpc;

import com.goneworlds.core.common.grpc.client.GrpcClientConfig;
import com.goneworlds.core.common.grpc.client.GrpcClientModule;
import com.goneworlds.core.common.grpc.client.GrpcClientThreadPoolConfig;
import com.goneworlds.core.common.grpc.server.GrpcServerModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 (Paquito) on 01/04/2024
 */

public class GrpcModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new GrpcClientModule());
        install(new GrpcServerModule());

        bind(GrpcService.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public GrpcThreadFactory provideGrpcThreadFactory() {
        return new GrpcThreadFactory("Gone-gRPC");
    }

    @Provides
    @Singleton
    @GrpcBinding
    public ThreadPoolExecutor provideThreadPoolExecutor(
            GrpcThreadFactory grpcThreadFactory,
            GrpcClientConfig clientConfig
    ) {
        GrpcClientThreadPoolConfig threadPoolConfig = clientConfig.threadPoolConfig();
        return new ThreadPoolExecutor(
                threadPoolConfig.corePoolSize(),
                threadPoolConfig.maximumPoolSize(),
                threadPoolConfig.keepAliveTime(),
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(threadPoolConfig.workQueueSize()),
                grpcThreadFactory,
                new ThreadPoolExecutor.CallerRunsPolicy()
        );
    }
}

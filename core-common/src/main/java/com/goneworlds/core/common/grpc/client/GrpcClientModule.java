package com.goneworlds.core.common.grpc.client;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import io.grpc.Channel;

/**
 * Created by Violetow9 on 16/08/2024
 */

public class GrpcClientModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GrpcClientConfigFactory.class)
                .to(EnvGrpcClientConfigFactory.class)
                .in(Singleton.class);
        
        bind(GrpcClientFactory.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public GrpcClientConfig provideGrpcClientConfig(GrpcClientConfigFactory grpcClientConfigFactory) {
        return grpcClientConfigFactory.createConfig();
    }

    @Provides
    @Singleton
    public Channel channel(GrpcClientFactory grpcClientFactory, GrpcClientConfig clientConfig) {
        return grpcClientFactory.newChannel(clientConfig);
    }
}

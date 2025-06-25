package com.goneworlds.core.common.grpc.server;

import com.goneworlds.core.common.bootstrap.CoreBootstrapException;
import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import io.grpc.Server;
import io.grpc.ServerServiceDefinition;

/**
 * Created by Violetow9 on 16/08/2024
 */

public class GrpcServerModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), ServerServiceDefinition.class);

        bind(GrpcServerFactory.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(StartGrpcServerPostLoadTask.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public Server grpcServer(GrpcServerFactory grpcServerFactory) {
        try {
            return grpcServerFactory.createServer();
        } catch (Exception e) {
            throw new CoreBootstrapException(e.getMessage());
        }
    }
}

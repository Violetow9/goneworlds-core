package com.goneworlds.core.common;

import com.goneworlds.core.common.grpc.GrpcModule;
import com.goneworlds.core.common.postloadtask.PostLoadTaskModule;
import com.goneworlds.core.common.rabbitmq.RabbitDevelopmentModule;
import com.goneworlds.core.common.rabbitmq.RabbitModule;
import com.goneworlds.core.common.serialization.GsonSerializationModule;
import com.goneworlds.core.common.server.ServerModule;
import com.goneworlds.core.common.shutdownhook.ShutdownHookModule;
import com.google.inject.AbstractModule;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 27/01/2025
 */

@RequiredArgsConstructor
public class CoreModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        binder().disableCircularProxies();

        install(new PostLoadTaskModule());
        install(new ServerModule());
        install(new ShutdownHookModule());
        install(new GsonSerializationModule());

        switch (this.environment) {
            case PROD -> {
                install(new RabbitModule());
                install(new GrpcModule());
            }
            case DEV -> {
                install(new RabbitDevelopmentModule());
            }
        }
    }
}

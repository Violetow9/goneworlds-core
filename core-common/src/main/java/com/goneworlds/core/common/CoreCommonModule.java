package com.goneworlds.core.common;

import com.goneworlds.core.common.grpc.GrpcModule;
import com.goneworlds.core.common.postloadtask.PostLoadTaskModule;
import com.goneworlds.core.common.rabbitmq.RabbitModule;
import com.goneworlds.core.common.serialization.GsonSerializationModule;
import com.goneworlds.core.common.server.ServerModule;
import com.goneworlds.core.common.shutdownhook.ShutdownHookModule;
import com.goneworlds.core.common.translation.TranslationModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class CoreCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        binder().disableCircularProxies();

        install(new PostLoadTaskModule());
        install(new ServerModule());
        install(new ShutdownHookModule());
        install(new GsonSerializationModule());
        install(new RabbitModule());
        install(new GrpcModule());
        install(new TranslationModule());
    }
}

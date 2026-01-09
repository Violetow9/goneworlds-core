package com.goneworlds.core.common;

import com.goneworlds.core.common.grpc.GrpcModule;
import com.goneworlds.core.common.rabbitmq.RabbitModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 08/01/2026
 */

public class CoreCommonProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new RabbitModule());
        install(new GrpcModule());
    }
}

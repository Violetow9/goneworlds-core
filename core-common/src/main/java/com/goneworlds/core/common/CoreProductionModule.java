package com.goneworlds.core.common;

import com.goneworlds.core.common.grpc.GrpcModule;
import com.goneworlds.core.common.rabbitmq.RabbitModule;
import com.goneworlds.core.common.translation.TranslationProductionModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class CoreProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new RabbitModule());
        install(new GrpcModule());
        install(new TranslationProductionModule());
    }
}

package com.goneworlds.core.common.rabbitmq;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitConsumerModule;
import com.goneworlds.core.common.rabbitmq.publisher.RabbitPublisherModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 16/01/2025
 */

public class RabbitModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(RabbitConfigFactory.class)
                .to(EnvRabbitConfigFactory.class)
                .in(Singleton.class);

        bind(RabbitConnectionFactory.class)
                .in(Singleton.class);

        install(new RabbitPublisherModule());
        install(new RabbitConsumerModule());
    }

    @Provides
    @Singleton
    public RabbitConfig provideRabbitConfig(RabbitConfigFactory rabbitConfigFactory) {
        return rabbitConfigFactory.createConfig();
    }
}

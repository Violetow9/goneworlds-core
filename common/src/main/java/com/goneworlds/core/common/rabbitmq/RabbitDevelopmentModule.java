package com.goneworlds.core.common.rabbitmq;

import com.goneworlds.core.common.rabbitmq.publisher.NoOpRabbitPublisher;
import com.goneworlds.core.common.rabbitmq.publisher.RabbitPublisher;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Development module that replaces RabbitMQ with no-op implementations.
 */

public class RabbitDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(RabbitPublisher.class).to(NoOpRabbitPublisher.class).in(Singleton.class);
    }
}

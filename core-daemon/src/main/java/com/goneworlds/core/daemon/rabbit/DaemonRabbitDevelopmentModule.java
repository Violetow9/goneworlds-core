package com.goneworlds.core.daemon.rabbit;

import com.google.inject.AbstractModule;

/**
 * Development module that skips RabbitMQ channel handlers.
 * In dev mode, we use NoOpRabbitPublisher and don't need actual RabbitMQ infrastructure.
 */

public class DaemonRabbitDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        // No bindings needed - we skip RabbitMQ infrastructure in dev mode
    }
}

package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 21/05/2025
 */

public class IdlingProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("game_creation")
                .to(IdlingRabbitConsumer.class)
                .in(Singleton.class);
    }
}

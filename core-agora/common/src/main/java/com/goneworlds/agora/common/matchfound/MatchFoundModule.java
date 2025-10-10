package com.goneworlds.agora.common.matchfound;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 09/01/2025
 */

public class MatchFoundModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(MatchService.class)
                .in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(
                binder(),
                String.class,
                RabbitMessageConsumer.class
        );

        rabbitMessageConsumerMapBinder
                .addBinding("match_found")
                .to(MatchFoundRabbitConsumer.class)
                .in(Singleton.class);

        rabbitMessageConsumerMapBinder
                .addBinding("match_found_expired")
                .to(MatchFoundFailedRabbitConsumer.class)
                .in(Singleton.class);
    }
}

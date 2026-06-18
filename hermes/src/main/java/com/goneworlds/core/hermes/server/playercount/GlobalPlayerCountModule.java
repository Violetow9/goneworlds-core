package com.goneworlds.core.hermes.server.playercount;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 11/06/2024
 */

public class GlobalPlayerCountModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GlobalPlayerCountService.class)
                .in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(
                binder(),
                String.class,
                RabbitMessageConsumer.class
        );
        rabbitMessageConsumerMapBinder
                .addBinding("update_global_player_count")
                .to(UpdateGlobalPlayerCountRabbitConsumer.class)
                .in(Singleton.class);
    }
}

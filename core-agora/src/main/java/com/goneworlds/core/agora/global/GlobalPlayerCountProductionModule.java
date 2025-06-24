package com.goneworlds.core.agora.global;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class GlobalPlayerCountProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        rabbitMessageConsumerMapBinder.addBinding("update_global_player_count").to(UpdateGlobalPlayerCountRabbitConsumer.class).in(Singleton.class);
    }
}

package com.goneworlds.core.agora.hero.selection.allow;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/9/25
 */

public class AllowLeaderToQueueProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder<String, RabbitMessageConsumer> consumerBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        consumerBinder.addBinding("allow_leader_to_queue").to(AllowLeaderToQueueRabbitConsumer.class).in(Singleton.class);
    }
}

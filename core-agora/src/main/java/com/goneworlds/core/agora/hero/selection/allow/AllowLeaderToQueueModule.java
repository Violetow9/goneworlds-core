package com.goneworlds.core.agora.hero.selection.allow;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/9/25
 */

public class AllowLeaderToQueueModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(AllowLeaderToQueueService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("allow_leader_to_queue")
                .to(AllowLeaderToQueueRabbitConsumer.class)
                .in(Singleton.class);
    }
}

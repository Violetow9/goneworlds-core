package com.goneworlds.core.agora.queue.join;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 12/24/24
 */

public class QueueJoinProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(QueueJoinResultMapper.class).in(Singleton.class);
        bind(QueueJoinStrategy.class).to(AstraeusQueueJoinStrategy.class).in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        rabbitMessageConsumerMapBinder.addBinding("queue_entry_leader_join").to(QueueEntryLeaderJoinRabbitConsumer.class).in(Singleton.class);
    }
}

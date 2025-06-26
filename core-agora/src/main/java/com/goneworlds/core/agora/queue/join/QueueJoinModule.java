package com.goneworlds.core.agora.queue.join;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 12/24/24
 */

public class QueueJoinModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(QueueJoinResultMapper.class)
                .in(Singleton.class);

        bind(QueueJoinStrategy.class)
                .to(AstraeusQueueJoinStrategy.class)
                .in(Singleton.class);

        bind(QueueJoinService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("queue_entry_leader_join")
                .to(QueueEntryLeaderJoinRabbitConsumer.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(QueueJoinEventListener.class)
                .in(Singleton.class);
    }
}

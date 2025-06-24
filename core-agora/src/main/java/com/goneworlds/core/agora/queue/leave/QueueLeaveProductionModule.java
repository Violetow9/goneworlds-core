package com.goneworlds.core.agora.queue.leave;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 12/24/24
 */

public class QueueLeaveProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(QueueLeaveStrategy.class)
                .to(AstraeusQueueLeaveStrategy.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("queue_entry_member_leave")
                .to(QueueEntryMemberLeaveRabbitConsumer.class)
                .in(Singleton.class);
    }
}

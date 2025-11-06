package com.goneworlds.core.agora.queue.join;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.lobby.QueueLeaderJoinedEvent;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 12/24/24
 */

public class JoinModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(JoinService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(LeaderJoinListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(QueueLeaderJoinedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(LeaderJoinedEventRabbitConsumer.class)
                .in(Singleton.class);
    }
}

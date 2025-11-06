package com.goneworlds.core.agora.heroselection.remove;

import com.goneworlds.core.agora.heroselection.join.LeaderJoinedEventRabbitConsumer;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.lobby.QueueLeaderJoinedEvent;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 10/10/25
 */

public class RemoveModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(RemoveListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(QueueLeaderJoinedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(LeaderJoinedEventRabbitConsumer.class)
                .in(Singleton.class);
    }
}

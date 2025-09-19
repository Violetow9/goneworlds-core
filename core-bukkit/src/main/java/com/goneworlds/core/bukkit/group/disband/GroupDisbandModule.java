package com.goneworlds.core.bukkit.group.disband;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.GroupDisbandedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class GroupDisbandModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(GroupDisbandEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(GroupDisbandedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(GroupDisbandedEventRabbitConsumer.class)
                .in(Singleton.class);
    }
}

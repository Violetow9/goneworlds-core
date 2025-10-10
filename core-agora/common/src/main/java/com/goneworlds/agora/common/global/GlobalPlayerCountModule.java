package com.goneworlds.agora.common.global;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.lobby.GlobalPlayerCountUpdatedEvent;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class GlobalPlayerCountModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GlobalPlayerCounter.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(GlobalPlayerCountUpdateEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(GlobalPlayerCountUpdatedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(GlobalPlayerCountUpdatedEventRabbitConsumer.class)
                .in(Singleton.class);
    }
}

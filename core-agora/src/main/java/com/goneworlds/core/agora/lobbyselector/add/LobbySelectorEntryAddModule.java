package com.goneworlds.core.agora.lobbyselector.add;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.lobby.LobbySelectorEntriesAddedEvent;
import com.goneworlds.proto.lobby.LobbySelectorEntryAddedEvent;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class LobbySelectorEntryAddModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder
                .addBinding()
                .to(LobbySelectorEntriesAddEventListener.class)
                .in(Singleton.class);
        listenerMultibinder
                .addBinding()
                .to(LobbySelectorEntryAddEventListener.class)
                .in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        rabbitMessageConsumerMapBinder
                .addBinding(LobbySelectorEntryAddedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(LobbySelectorEntryAddedEventRabbitConsumer.class)
                .in(Singleton.class);
        rabbitMessageConsumerMapBinder
                .addBinding(LobbySelectorEntriesAddedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(LobbySelectorEntriesAddedEventRabbitConsumer.class)
                .in(Singleton.class);
    }
}

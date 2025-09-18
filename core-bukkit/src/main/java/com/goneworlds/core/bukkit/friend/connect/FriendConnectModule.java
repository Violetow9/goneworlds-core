package com.goneworlds.core.bukkit.friend.connect;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.FriendConnectedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class FriendConnectModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(FriendConnectEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(FriendConnectedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(FriendConnectedEventRabbitConsumer.class)
                .in(Singleton.class);
    }
}

package com.goneworlds.core.bukkit.friend.disconnect;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.FriendDisconnectedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class FriendDisconnectModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(FriendDisconnectEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(FriendDisconnectedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(FriendDisconnectedEventRabbitConsumer.class)
                .in(Singleton.class);
    }
}

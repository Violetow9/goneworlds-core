package com.goneworlds.core.bukkit.friend.request.accept;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.FriendRequestAcceptedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendRequestAcceptModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder.addBinding()
                .to(FriendRequestAcceptedEventListener.class)
                .in(Singleton.class);
        listenerMultibinder.addBinding()
                .to(FriendRequestAcceptEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, FriendCommandExecutor.class)
                .addBinding("accept")
                .to(FriendRequestAcceptCommandExecutor.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(FriendRequestAcceptedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(FriendRequestAcceptedEventRabbitConsumer.class)
                .in(Singleton.class);
    }
}

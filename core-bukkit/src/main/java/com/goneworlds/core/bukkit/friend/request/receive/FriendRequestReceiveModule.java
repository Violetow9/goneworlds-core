package com.goneworlds.core.bukkit.friend.request.receive;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.FriendRequestReceivedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class FriendRequestReceiveModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(FriendRequestReceiveEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(FriendRequestReceivedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(FriendRequestReceiveRabbitConsumer.class)
                .in(Singleton.class);
    }
}

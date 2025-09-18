package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.GroupMemberChattedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupChatModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder.addBinding()
                .to(GroupMemberChattedEventListener.class)
                .in(Singleton.class);
        listenerMultibinder.addBinding()
                .to(GroupChatEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class)
                .addBinding("chat")
                .to(GroupChatCommandExecutor.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(GroupMemberChattedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(GroupMemberChattedEventRabbitConsumer.class)
                .in(Singleton.class);
    }
}

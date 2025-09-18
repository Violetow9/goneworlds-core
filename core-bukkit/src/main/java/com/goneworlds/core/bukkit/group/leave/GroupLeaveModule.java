package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.GroupMemberLeftEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupLeaveModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder.addBinding()
                .to(GroupLeaveListener.class)
                .in(Singleton.class);
        listenerMultibinder.addBinding()
                .to(GroupLeaveEventListener.class)
                .in(Singleton.class);
        listenerMultibinder.addBinding()
                .to(GroupMemberLeftEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class)
                .addBinding("leave")
                .to(GroupLeaveCommandExecutor.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(GroupMemberLeftEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(GroupMemberLeftEventRabbitConsumer.class)
                .in(Singleton.class);
    }
}

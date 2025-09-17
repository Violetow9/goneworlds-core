package com.goneworlds.core.bukkit.group.join;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.GroupMemberJoinedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupJoinModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupJoinService.class)
                .in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> routeBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        routeBinder
                .addBinding(GroupMemberJoinedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(GroupMemberJoinRabbitConsumer.class)
                .in(Singleton.class);
    }
}

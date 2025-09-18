package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.GroupInvitationReceivedEvent;
import com.goneworlds.proto.core.GroupMemberInvitedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupInviteModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupInviteService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class)
                .addBinding("invite")
                .to(GroupInviteCommandExecutor.class)
                .in(Singleton.class);

        bind(GroupInviteStrategy.class)
                .to(AstraeusGroupInviteStrategy.class)
                .in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(
                binder(),
                String.class,
                RabbitMessageConsumer.class
        );
        rabbitMessageConsumerMapBinder
                .addBinding(GroupMemberInvitedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(GroupMemberInviteRabbitConsumer.class)
                .in(Singleton.class);
        rabbitMessageConsumerMapBinder
                .addBinding(GroupInvitationReceivedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(GroupInvitationReceivedRabbitMessage.class)
                .in(Singleton.class);
    }
}

package com.goneworlds.core.bukkit.group.invitation.decline;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.GroupInvitationDeclinedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationDeclineModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupInvitationDeclineService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(GroupInvitationDeclineEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(GroupInvitationDeclinedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(GroupInvitationDeclinedEventRabbitConsumer.class)
                .in(Singleton.class);
    }
}

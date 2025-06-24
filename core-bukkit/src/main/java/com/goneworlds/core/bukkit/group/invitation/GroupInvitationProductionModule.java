package com.goneworlds.core.bukkit.group.invitation;

import com.goneworlds.core.bukkit.group.invitation.accept.GroupInvitationAcceptProductionModule;
import com.goneworlds.core.bukkit.group.invitation.decline.GroupInvitationDeclineProductionModule;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new GroupInvitationAcceptProductionModule());
        install(new GroupInvitationDeclineProductionModule());

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        rabbitMessageConsumerMapBinder.addBinding("group_invitation_expired").to(GroupInvitationExpiredRabbitConsumer.class).in(Singleton.class);
    }
}

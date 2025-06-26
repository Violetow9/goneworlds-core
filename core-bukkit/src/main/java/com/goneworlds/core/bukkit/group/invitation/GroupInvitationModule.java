package com.goneworlds.core.bukkit.group.invitation;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.bukkit.group.invitation.accept.GroupInvitationAcceptModule;
import com.goneworlds.core.bukkit.group.invitation.decline.GroupInvitationDeclineModule;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new GroupInvitationAcceptModule());
        install(new GroupInvitationDeclineModule());

        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class)
                .addBinding("invitation")
                .to(GroupInvitationCommandExecutor.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("group_invitation_expired")
                .to(GroupInvitationExpiredRabbitConsumer.class)
                .in(Singleton.class);
    }
}

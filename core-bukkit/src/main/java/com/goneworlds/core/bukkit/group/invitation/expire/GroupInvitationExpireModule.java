package com.goneworlds.core.bukkit.group.invitation.expire;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class GroupInvitationExpireModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupInvitationExpireService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("group_invitation_expired")
                .to(GroupInvitationExpireRabbitConsumer.class)
                .in(Singleton.class);
    }
}

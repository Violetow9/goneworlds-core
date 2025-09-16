package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

import java.util.List;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupInviteModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupInviteService.class)
                .in(Singleton.class);

        bind(GroupInviteResponseMapper.class)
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
                .addBinding("group_member_invite")
                .to(GroupMemberInviteRabbitConsumer.class)
                .in(Singleton.class);
        rabbitMessageConsumerMapBinder
                .addBinding("group_invitation_received")
                .to(GroupInvitationReceivedRabbitMessage.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public GroupInviteController provideGroupInviteController(
            PreventSelfGroupInviteController preventSelfGroupInviteController,
            TargetAlreadyInGroupInviteController targetAlreadyInGroupInviteController
    ) {
        return new CompositeGroupInviteController(List.of(
                preventSelfGroupInviteController,
                targetAlreadyInGroupInviteController
        ));
    }
}

package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.goneworlds.core.bukkit.group.invite.GroupInvitationReceivedRabbitMessage;
import com.goneworlds.core.bukkit.group.invite.GroupMemberInviteRabbitConsumer;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendRemoveModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(FriendRemoveStrategy.class)
                .to(AstraeusFriendRemoveStrategy.class)
                .in(Singleton.class);

        bind(FriendRemoveService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, FriendCommandExecutor.class)
                .addBinding("remove")
                .to(FriendRemoveCommandExecutor.class)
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
                .addBinding("group_member_invite_received")
                .to(GroupInvitationReceivedRabbitMessage.class)
                .in(Singleton.class);
    }
}

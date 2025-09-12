package com.goneworlds.core.bukkit.group;

import com.goneworlds.core.bukkit.group.chat.GroupChatModule;
import com.goneworlds.core.bukkit.group.invitation.GroupInvitationModule;
import com.goneworlds.core.bukkit.group.invite.GroupInviteModule;
import com.goneworlds.core.bukkit.group.join.GroupJoinModule;
import com.goneworlds.core.bukkit.group.kick.GroupKickModule;
import com.goneworlds.core.bukkit.group.leave.GroupLeaveModule;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.astraeus.group.GroupServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import io.grpc.Channel;
import org.bukkit.command.Command;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class);

        install(new GroupInviteModule());
        install(new GroupLeaveModule());
        install(new GroupChatModule());
        install(new GroupJoinModule());
        install(new GroupInvitationModule());
        install(new GroupKickModule());

        bind(GroupRepository.class)
                .to(InMemoryGroupRepository.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Command.class)
                .addBinding()
                .to(GroupCommand.class)
                .in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        rabbitMessageConsumerMapBinder
                .addBinding("register_group")
                .to(RegisterGroupRabbitMessageConsumer.class)
                .in(Singleton.class);
        rabbitMessageConsumerMapBinder
                .addBinding("unregister_group")
                .to(UnRegisterGroupRabbitMessageConsumer.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public GroupServiceGrpc.GroupServiceBlockingStub provideGroupServiceBlockingStub(
            Channel channel
    ) {
        return GroupServiceGrpc.newBlockingStub(channel);
    }
}

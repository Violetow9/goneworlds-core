package com.goneworlds.core.bukkit.group;

import com.goneworlds.core.bukkit.group.chat.GroupChatModule;
import com.goneworlds.core.bukkit.group.invitation.GroupInvitationCommonModule;
import com.goneworlds.core.bukkit.group.invite.GroupInviteCommonModule;
import com.goneworlds.core.bukkit.group.join.GroupJoinCommonModule;
import com.goneworlds.core.bukkit.group.kick.GroupKickCommonModule;
import com.goneworlds.core.bukkit.group.leave.GroupLeaveCommonModule;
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

        install(new GroupInviteCommonModule());
        install(new GroupLeaveCommonModule());
        install(new GroupChatModule());
        install(new GroupJoinCommonModule());
        install(new GroupInvitationCommonModule());
        install(new GroupKickCommonModule());

        Multibinder.newSetBinder(binder(), Command.class)
                .addBinding()
                .to(GroupCommand.class)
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

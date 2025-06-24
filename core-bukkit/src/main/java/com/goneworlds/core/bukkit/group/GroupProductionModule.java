package com.goneworlds.core.bukkit.group;

import com.goneworlds.core.bukkit.group.chat.GroupChatProductionModule;
import com.goneworlds.core.bukkit.group.invitation.GroupInvitationProductionModule;
import com.goneworlds.core.bukkit.group.invite.GroupInviteProductionModule;
import com.goneworlds.core.bukkit.group.join.GroupJoinProductionModule;
import com.goneworlds.core.bukkit.group.kick.GroupKickProductionModule;
import com.goneworlds.core.bukkit.group.leave.GroupLeaveProductionModule;
import com.goneworlds.proto.astraeus.group.GroupServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import io.grpc.Channel;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new GroupInviteProductionModule());
        install(new GroupLeaveProductionModule());
        install(new GroupChatProductionModule());
        install(new GroupJoinProductionModule());
        install(new GroupInvitationProductionModule());
        install(new GroupKickProductionModule());
    }

    @Provides
    @Singleton
    public GroupServiceGrpc.GroupServiceBlockingStub provideGroupServiceBlockingStub(Channel channel) {
        return GroupServiceGrpc.newBlockingStub(channel);
    }
}

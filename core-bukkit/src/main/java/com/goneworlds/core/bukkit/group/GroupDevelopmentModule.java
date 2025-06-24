package com.goneworlds.core.bukkit.group;

import com.goneworlds.core.bukkit.group.chat.GroupChatDevelopmentModule;
import com.goneworlds.core.bukkit.group.invitation.GroupInvitationDevelopmentModule;
import com.goneworlds.core.bukkit.group.invite.GroupInviteDevelopmentModule;
import com.goneworlds.core.bukkit.group.kick.GroupKickDevelopmentModule;
import com.goneworlds.core.bukkit.group.leave.GroupLeaveDevelopmentModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new GroupInviteDevelopmentModule());
        install(new GroupLeaveDevelopmentModule());
        install(new GroupChatDevelopmentModule());
        install(new GroupInvitationDevelopmentModule());
        install(new GroupKickDevelopmentModule());
    }
}

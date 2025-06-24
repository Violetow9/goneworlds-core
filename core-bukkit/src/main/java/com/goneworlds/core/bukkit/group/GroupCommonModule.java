package com.goneworlds.core.bukkit.group;

import com.goneworlds.core.bukkit.group.chat.GroupChatCommonModule;
import com.goneworlds.core.bukkit.group.invitation.GroupInvitationCommonModule;
import com.goneworlds.core.bukkit.group.invite.GroupInviteCommonModule;
import com.goneworlds.core.bukkit.group.join.GroupJoinCommonModule;
import com.goneworlds.core.bukkit.group.kick.GroupKickCommonModule;
import com.goneworlds.core.bukkit.group.leave.GroupLeaveCommonModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.command.Command;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class);

        install(new GroupInviteCommonModule());
        install(new GroupLeaveCommonModule());
        install(new GroupChatCommonModule());
        install(new GroupJoinCommonModule());
        install(new GroupInvitationCommonModule());
        install(new GroupKickCommonModule());

        Multibinder<Command> commandBinder = Multibinder.newSetBinder(binder(), Command.class);
        commandBinder.addBinding().to(GroupCommand.class).in(Singleton.class);
    }
}

package com.goneworlds.core.bukkit.group.invitation;

import com.goneworlds.core.bukkit.group.invitation.accept.GroupInvitationAcceptDevelopmentModule;
import com.goneworlds.core.bukkit.group.invitation.decline.GroupInvitationDeclineDevelopmentModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new GroupInvitationAcceptDevelopmentModule());
        install(new GroupInvitationDeclineDevelopmentModule());
    }
}

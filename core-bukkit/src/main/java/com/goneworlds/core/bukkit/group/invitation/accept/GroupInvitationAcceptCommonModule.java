package com.goneworlds.core.bukkit.group.invitation.accept;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationAcceptCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupInvitationAcceptService.class).to(DefaultGroupInvitationAcceptService.class).in(Singleton.class);
    }
}

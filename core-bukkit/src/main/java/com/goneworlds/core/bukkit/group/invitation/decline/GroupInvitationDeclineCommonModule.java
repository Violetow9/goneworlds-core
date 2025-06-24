package com.goneworlds.core.bukkit.group.invitation.decline;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationDeclineCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupInvitationDeclineService.class).to(DefaultGroupInvitationDeclineService.class).in(Singleton.class);
    }
}

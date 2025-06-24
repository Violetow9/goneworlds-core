package com.goneworlds.core.bukkit.group.invitation.decline;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationDeclineProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupInvitationDeclineResultMapper.class).in(Singleton.class);
        bind(GroupInvitationDeclineStrategy.class).to(AstraeusGroupInvitationDeclineStrategy.class).in(Singleton.class);
    }
}

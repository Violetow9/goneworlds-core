package com.goneworlds.core.bukkit.group.invitation.accept;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationAcceptModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupInvitationAcceptResultMapper.class)
                .in(Singleton.class);

        bind(GroupInvitationAcceptStrategy.class)
                .to(AstraeusGroupInvitationAcceptStrategy.class)
                .in(Singleton.class);

        bind(GroupInvitationAcceptService.class)
                .in(Singleton.class);
    }
}

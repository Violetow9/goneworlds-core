package com.goneworlds.core.bukkit.group.invitation;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.bukkit.group.invitation.accept.GroupInvitationAcceptModule;
import com.goneworlds.core.bukkit.group.invitation.cancel.GroupInvitationCancelModule;
import com.goneworlds.core.bukkit.group.invitation.decline.GroupInvitationDeclineModule;
import com.goneworlds.core.bukkit.group.invitation.expire.GroupInvitationExpireModule;
import com.goneworlds.core.bukkit.group.invitation.receive.GroupInvitationReceiveModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new GroupInvitationAcceptModule());
        install(new GroupInvitationCancelModule());
        install(new GroupInvitationDeclineModule());
        install(new GroupInvitationExpireModule());
        install(new GroupInvitationReceiveModule());

        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class)
                .addBinding("invitation")
                .to(GroupInvitationCommandExecutor.class)
                .in(Singleton.class);
    }
}

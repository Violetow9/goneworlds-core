package com.goneworlds.core.bukkit.group.invitation;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.bukkit.group.invitation.accept.GroupInvitationAcceptCommonModule;
import com.goneworlds.core.bukkit.group.invitation.decline.GroupInvitationDeclineCommonModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new GroupInvitationAcceptCommonModule());
        install(new GroupInvitationDeclineCommonModule());

        MapBinder<String, GroupCommandExecutor> groupCommandExecutorMapBinder = MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class);
        groupCommandExecutorMapBinder.addBinding("invitation").to(GroupInvitationCommandExecutor.class).in(Singleton.class);
    }
}

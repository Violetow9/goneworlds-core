package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupInviteCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupInviteService.class).to(DefaultGroupInviteService.class).in(Singleton.class);
        bind(GroupInviteResultMapper.class).in(Singleton.class);

        MapBinder<String, GroupCommandExecutor> groupCommandExecutorMapBinder = MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class);
        groupCommandExecutorMapBinder.addBinding("invite").to(GroupInviteCommandExecutor.class).in(Singleton.class);
    }
}

package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupLeaveCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupLeaveService.class).to(DefaultGroupLeaveService.class).in(Singleton.class);
        bind(GroupLeaveResultMapper.class).in(Singleton.class);

        MapBinder<String, GroupCommandExecutor> groupCommandExecutorMapBinder = MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class);
        groupCommandExecutorMapBinder.addBinding("leave").to(GroupLeaveCommandExecutor.class).in(Singleton.class);
    }
}

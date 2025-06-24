package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupKickCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupKickService.class).to(DefaultGroupKickService.class).in(Singleton.class);

        MapBinder<String, GroupCommandExecutor> groupCommandExecutorMapBinder = MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class);
        groupCommandExecutorMapBinder.addBinding("kick").to(GroupKickCommandExecutor.class).in(Singleton.class);
    }
}

package com.goneworlds.core.bukkit.group.info;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInfoModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupInfoStrategy.class)
                .to(AstraeusGroupInfoStrategy.class)
                .in(Singleton.class);

        bind(GroupInfoService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class)
                .addBinding("info")
                .to(GroupInfoCommandExecutor.class)
                .in(Singleton.class);
    }
}

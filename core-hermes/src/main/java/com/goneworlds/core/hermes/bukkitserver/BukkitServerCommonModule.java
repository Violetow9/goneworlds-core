package com.goneworlds.core.hermes.bukkitserver;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 12/24/24
 */

public class BukkitServerCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(BukkitServerMapper.class)
                .in(Singleton.class);

        bind(BukkitServerService.class)
                .to(VelocityBukkitServerService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(BukkitServerFetchPostLoadTask.class)
                .in(Singleton.class);
    }
}

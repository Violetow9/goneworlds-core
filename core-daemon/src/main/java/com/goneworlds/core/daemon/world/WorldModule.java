package com.goneworlds.core.daemon.world;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.event.Listener;

public class WorldModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(WorldEventListener.class);
    }

    @ProvidesIntoSet
    @Singleton
    public PostLoadTask provideGameWorldConfiguratorTask(
            WorldService worldService,
            WorldConfigurator worldConfigurator
    ) {
        return new WorldConfiguratorTask(
                worldService,
                WorldType.GAME,
                worldConfigurator
        );
    }

    @ProvidesIntoSet
    @Singleton
    public PostLoadTask provideLobbyWorldConfiguratorTask(
            WorldService worldService,
            WorldConfigurator worldConfigurator
    ) {
        return new WorldConfiguratorTask(
                worldService,
                WorldType.LOBBY,
                worldConfigurator
        );
    }


}

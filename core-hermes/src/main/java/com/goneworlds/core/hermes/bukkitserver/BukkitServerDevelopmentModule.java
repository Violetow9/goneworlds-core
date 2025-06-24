package com.goneworlds.core.hermes.bukkitserver;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class BukkitServerDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(BukkitServerRepository.class)
                .to(InMemoryBukkitServerRepository.class)
                .in(Singleton.class);
    }
}

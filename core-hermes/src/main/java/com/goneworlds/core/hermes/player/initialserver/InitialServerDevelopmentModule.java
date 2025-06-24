package com.goneworlds.core.hermes.player.initialserver;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class InitialServerDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(InitialServerService.class)
                .to(RandomInitialServerService.class)
                .in(Singleton.class);
    }
}

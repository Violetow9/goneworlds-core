package com.goneworlds.core.hermes.player.initialserver;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class InitialServerProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(InitialServerMapper.class)
                .in(Singleton.class);

        bind(InitialServerService.class)
                .to(AstraeusInitialServerService.class)
                .in(Singleton.class);
    }
}

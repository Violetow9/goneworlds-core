package com.goneworlds.core.hermes.server.fallback;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class FallbackServerProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(FallbackServerService.class)
                .to(AstraeusFallbackServerService.class)
                .in(Singleton.class);
    }
}

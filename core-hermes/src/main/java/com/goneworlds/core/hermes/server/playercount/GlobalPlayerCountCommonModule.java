package com.goneworlds.core.hermes.server.playercount;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 11/06/2024
 */

public class GlobalPlayerCountCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GlobalPlayerCountService.class).in(Singleton.class);
    }
}

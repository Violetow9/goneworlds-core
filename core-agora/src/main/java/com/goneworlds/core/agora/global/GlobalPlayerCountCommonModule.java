package com.goneworlds.core.agora.global;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class GlobalPlayerCountCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GlobalPlayerCountService.class).in(Singleton.class);
    }
}

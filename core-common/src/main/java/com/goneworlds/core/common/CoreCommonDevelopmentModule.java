package com.goneworlds.core.common;

import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 08/01/2026
 */

public class CoreCommonDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new CoreCommonModule());
    }
}

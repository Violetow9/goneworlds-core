package com.goneworlds.core.common;

import com.goneworlds.core.common.translation.TranslationDevelopmentModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class CoreDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new TranslationDevelopmentModule());
    }
}

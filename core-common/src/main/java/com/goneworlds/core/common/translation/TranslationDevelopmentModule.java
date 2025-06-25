package com.goneworlds.core.common.translation;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class TranslationDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(TranslationRepository.class)
                .to(FakeTranslationRepository.class)
                .in(Singleton.class);
    }
}

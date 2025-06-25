package com.goneworlds.core.common.translation;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class TranslationCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(LanguageMapper.class)
                .in(Singleton.class);

        bind(TranslationCache.class)
                .to(InMemoryTranslationCache.class)
                .in(Singleton.class);

        bind(Translator.class)
                .in(Singleton.class);

        bind(TranslationService.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public ArgumentApplier provideArgumentApplier() {
        return new ArgumentApplier("%");
    }
}

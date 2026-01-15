package com.goneworlds.core.bukkit.translation;

import com.goneworlds.core.common.CoreEnvironment;
import com.goneworlds.proto.astraeus.translation.message.MessageServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 12/24/24
 */

@RequiredArgsConstructor
public class TranslationModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        bind(LanguageMapper.class);
        bind(TranslationCache.class).to(InMemoryTranslationCache.class);
        bind(Translator.class);
        bind(TranslationService.class);

        switch (this.environment) {
            case PROD -> {
                bind(TranslationRepository.class).to(AstraeusTranslationRepository.class);
                bind(MessageServiceGrpc.MessageServiceBlockingStub.class)
                        .toProvider(GrpcMessageServiceProvider.class)
                        .in(Singleton.class);
            }
            case DEV -> {
                bind(TranslationRepository.class).to(InMemoryTranslationRepository.class);
            }
        }
    }

    @Provides
    @Singleton
    public ArgumentApplier provideArgumentApplier() {
        return new ArgumentApplier("%");
    }
}

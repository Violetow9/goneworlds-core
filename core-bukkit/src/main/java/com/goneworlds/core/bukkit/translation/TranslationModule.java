package com.goneworlds.core.bukkit.translation;

import com.goneworlds.proto.astraeus.translation.message.MessageServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import io.grpc.Channel;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 12/24/24
 */

public class TranslationModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(LanguageMapper.class)
                .in(Singleton.class);

        bind(TranslationCache.class)
                .to(InMemoryTranslationCache.class)
                .in(Singleton.class);

        bind(TranslationRepository.class)
                .to(AstraeusTranslationRepository.class)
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

    @Provides
    @Singleton
    public MessageServiceGrpc.MessageServiceBlockingStub provideMessageServiceGrpc(
            Channel channel
    ) {
        return MessageServiceGrpc.newBlockingStub(channel)
                .withDeadlineAfter(30, TimeUnit.SECONDS);
    }
}

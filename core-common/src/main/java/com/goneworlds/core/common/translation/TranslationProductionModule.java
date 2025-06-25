package com.goneworlds.core.common.translation;

import com.goneworlds.proto.astraeus.translation.message.MessageServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import io.grpc.Channel;

/**
 * Created by Violetow9 on 12/24/24
 */

public class TranslationProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(TranslationRepository.class)
                .to(AstraeusTranslationRepository.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public MessageServiceGrpc.MessageServiceBlockingStub provideMessageServiceGrpc(
            Channel channel
    ) {
        return MessageServiceGrpc.newBlockingStub(channel);
    }
}

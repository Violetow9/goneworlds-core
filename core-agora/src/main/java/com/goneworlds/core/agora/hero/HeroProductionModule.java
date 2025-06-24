package com.goneworlds.core.agora.hero;

import com.goneworlds.core.agora.hero.selection.HeroSelectionProductionModule;
import com.goneworlds.proto.astraeus.hero.HeroServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import io.grpc.Channel;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroRemoteFetcher.class).to(AstraeusHeroRemoteFetcher.class).in(Singleton.class);
        install(new HeroSelectionProductionModule());
    }

    @Provides
    @Singleton
    public HeroServiceGrpc.HeroServiceBlockingStub provideHeroServiceBlockingStub(Channel channel) {
        return HeroServiceGrpc.newBlockingStub(channel);
    }
}

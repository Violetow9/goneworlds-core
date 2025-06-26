package com.goneworlds.core.agora.hero;

import com.goneworlds.core.agora.hero.selection.HeroSelectionModule;
import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.proto.astraeus.hero.HeroServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import io.grpc.Channel;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new HeroSelectionModule());

        bind(HeroRepository.class)
                .to(InMemoryHeroRepository.class)
                .in(Singleton.class);

        bind(HeroService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(HeroRemoteFetchTask.class)
                .in(Singleton.class);

        bind(HeroRemoteFetcher.class)
                .to(AstraeusHeroRemoteFetcher.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public HeroServiceGrpc.HeroServiceBlockingStub provideHeroServiceBlockingStub(Channel channel) {
        return HeroServiceGrpc.newBlockingStub(channel);
    }
}

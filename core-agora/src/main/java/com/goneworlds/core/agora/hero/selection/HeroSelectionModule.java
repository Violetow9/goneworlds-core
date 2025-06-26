package com.goneworlds.core.agora.hero.selection;

import com.goneworlds.core.agora.hero.selection.allow.AllowLeaderToQueueModule;
import com.goneworlds.core.agora.hero.selection.confirm.HeroSelectionConfirmModule;
import com.goneworlds.core.agora.hero.selection.join.HeroSelectionJoinModule;
import com.goneworlds.core.agora.hero.selection.leave.HeroSelectionLeaveModule;
import com.goneworlds.core.agora.hero.selection.select.primary.SelectPrimaryHeroModule;
import com.goneworlds.core.agora.hero.selection.select.secondary.SelectSecondaryHeroModule;
import com.goneworlds.core.agora.hero.selection.select.tertiary.SelectTertiaryHeroModule;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import io.grpc.Channel;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroSelectionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroSelectionRepository.class)
                .to(InMemoryHeroSelectionRepository.class)
                .in(Singleton.class);

        install(new HeroSelectionJoinModule());
        install(new HeroSelectionLeaveModule());
        install(new SelectPrimaryHeroModule());
        install(new SelectSecondaryHeroModule());
        install(new SelectTertiaryHeroModule());
        install(new HeroSelectionConfirmModule());
        install(new AllowLeaderToQueueModule());
    }

    @Provides
    @Singleton
    public HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub provideHeroSelectionServiceBlockingStub(Channel channel) {
        return HeroSelectionServiceGrpc.newBlockingStub(channel);
    }
}

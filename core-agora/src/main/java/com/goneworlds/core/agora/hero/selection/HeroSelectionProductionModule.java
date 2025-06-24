package com.goneworlds.core.agora.hero.selection;

import com.goneworlds.core.agora.hero.selection.allow.AllowLeaderToQueueProductionModule;
import com.goneworlds.core.agora.hero.selection.confirm.HeroSelectionConfirmProductionModule;
import com.goneworlds.core.agora.hero.selection.join.HeroSelectionJoinProductionModule;
import com.goneworlds.core.agora.hero.selection.leave.HeroSelectionLeaveProductionModule;
import com.goneworlds.core.agora.hero.selection.select.primary.SelectPrimaryHeroProductionModule;
import com.goneworlds.core.agora.hero.selection.select.secondary.SelectSecondaryHeroProductionModule;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import io.grpc.Channel;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroSelectionProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new HeroSelectionJoinProductionModule());
        install(new HeroSelectionLeaveProductionModule());
        install(new SelectPrimaryHeroProductionModule());
        install(new SelectSecondaryHeroProductionModule());
        install(new HeroSelectionConfirmProductionModule());
        install(new AllowLeaderToQueueProductionModule());
    }

    @Provides
    @Singleton
    public HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub provideHeroSelectionServiceBlockingStub(Channel channel) {
        return HeroSelectionServiceGrpc.newBlockingStub(channel);
    }
}

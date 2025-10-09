package com.goneworlds.agora.heroselection;

import com.goneworlds.agora.heroselection.clear.ClearModule;
import com.goneworlds.agora.heroselection.join.JoinBinding;
import com.goneworlds.agora.heroselection.join.JoinModule;
import com.goneworlds.agora.heroselection.leave.LeaveModule;
import com.goneworlds.agora.heroselection.select.SelectModule;
import com.goneworlds.core.bukkit.api.menu.MenuAdapter;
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

        bind(HeroSelectionService.class)
                .in(Singleton.class);

        install(new ClearModule());
        install(new JoinModule());
        install(new LeaveModule());
        install(new SelectModule());

        bind(HeroSelectionMenuAdapter.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub provideHeroSelectionServiceBlockingStub(
            Channel channel
    ) {
        return HeroSelectionServiceGrpc.newBlockingStub(channel);
    }

    @Provides
    @Singleton
    @JoinBinding
    public MenuAdapter provideMenuAdapter(HeroSelectionMenuAdapter heroSelectionMenuAdapter) {
        return MenuAdapter.of(
                heroSelectionMenuAdapter,
                heroSelectionMenuAdapter,
                heroSelectionMenuAdapter
        );
    }
}

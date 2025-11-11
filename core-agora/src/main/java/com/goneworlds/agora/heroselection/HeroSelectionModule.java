package com.goneworlds.agora.heroselection;

import com.goneworlds.agora.heroselection.clear.ClearModule;
import com.goneworlds.agora.heroselection.join.JoinModule;
import com.goneworlds.agora.heroselection.leave.LeaveModule;
import com.goneworlds.agora.heroselection.ready.ReadyModule;
import com.goneworlds.agora.heroselection.remove.RemoveModule;
import com.goneworlds.agora.heroselection.select.SelectModule;
import com.goneworlds.agora.heroselection.waiting.WaitingModule;
import com.goneworlds.core.bukkit.menu.*;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import io.grpc.Channel;

import java.util.List;
import java.util.Set;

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

        bind(HeroSelectionMenuOpenHandler.class)
                .in(Singleton.class);

        Multibinder<MenuOpenHandler> menuOpenHandlerMultibinder = Multibinder.newSetBinder(
                binder(),
                MenuOpenHandler.class,
                HeroSelectionBinding.class
        );
        menuOpenHandlerMultibinder.addBinding()
                .to(HeroSelectionMenuOpenHandler.class)
                .in(Singleton.class);
        
        Multibinder.newSetBinder(binder(), MenuCloseHandler.class, HeroSelectionBinding.class);

        bind(HeroSelectionMenuTitleProvider.class)
                .in(Singleton.class);

        install(new ClearModule());
        install(new JoinModule());
        install(new LeaveModule());
        install(new ReadyModule());
        install(new RemoveModule());
        install(new SelectModule());
        install(new WaitingModule());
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
    @HeroSelectionBinding
    public MenuOptions provideMenuOptions() {
        return MenuOptions.builder()
                .isCloseable(true)
                .rows(6)
                .build();
    }

    @Provides
    @Singleton
    @HeroSelectionBinding
    public MenuAdapter provideMenuAdapter(
            @HeroSelectionBinding MenuOptions menuOptions,
            HeroSelectionMenuTitleProvider menuTitleProvider,
            @HeroSelectionBinding Set<MenuOpenHandler> menuOpenHandlers,
            @HeroSelectionBinding Set<MenuCloseHandler> menuCloseHandlers
    ) {
        return new MenuAdapter(
                menuOptions,
                menuTitleProvider,
                new CompositeMenuOpenHandler(List.copyOf(menuOpenHandlers)),
                new CompositeMenuCloseHandler(menuCloseHandlers)
        );
    }
}

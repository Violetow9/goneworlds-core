package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionJoinModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroSelectionJoinMapper.class)
                .in(Singleton.class);

        bind(HeroSelectionJoinStrategy.class)
                .to(AstraeusHeroSelectionJoinStrategy.class)
                .in(Singleton.class);

        bind(HeroSelectionJoinService.class)
                .in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder
                .addBinding()
                .to(PlayerHeroSelectionJoinListener.class)
                .in(Singleton.class);
        listenerMultibinder
                .addBinding()
                .to(HeroSelectionJoinFailEventListener.class)
                .in(Singleton.class);
        listenerMultibinder
                .addBinding()
                .to(HeroSelectionJoinEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("queue_entry_leader_join_hero_selection")
                .to(QueueEntryLeaderJoinRabbitConsumer.class)
                .in(Singleton.class);
    }

    @ProvidesIntoSet
    @Singleton
    public Listener provideHeroSelectionFailListener(
            MenuService menuService,
            HotbarService hotbarService
    ) {
        return new HeroSelectionJoinFailEventListener(
                menuService,
                hotbarService
        );
    }
}

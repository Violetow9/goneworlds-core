package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionJoinModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroSelectionJoinResultMapper.class)
                .in(Singleton.class);

        bind(HeroSelectionJoinStrategy.class)
                .to(AstraeusHeroSelectionJoinStrategy.class)
                .in(Singleton.class);

        bind(HeroSelectionJoinService.class)
                .in(Singleton.class);

        Multibinder<Listener> listenerBinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerBinder
                .addBinding()
                .to(HeroSelectionJoinEventListener.class)
                .in(Singleton.class);
        listenerBinder
                .addBinding()
                .to(OpenHeroSelectionMenuEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("queue_entry_leader_join_hero_selection")
                .to(QueueEntryLeaderJoinRabbitConsumer.class)
                .in(Singleton.class);
    }
}

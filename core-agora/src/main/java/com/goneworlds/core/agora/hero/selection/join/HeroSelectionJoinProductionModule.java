package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionJoinProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroSelectionJoinResultMapper.class).in(Singleton.class);
        bind(HeroSelectionJoinStrategy.class).to(AstraeusHeroSelectionJoinStrategy.class).in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        rabbitMessageConsumerMapBinder.addBinding("queue_entry_leader_join_hero_selection").to(QueueEntryLeaderJoinRabbitConsumer.class).in(Singleton.class);
    }
}

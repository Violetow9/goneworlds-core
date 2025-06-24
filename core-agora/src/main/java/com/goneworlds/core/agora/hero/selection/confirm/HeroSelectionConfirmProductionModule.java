package com.goneworlds.core.agora.hero.selection.confirm;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionConfirmProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroSelectionConfirmStrategy.class).to(AstraeusHeroSelectionConfirmStrategy.class).in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        rabbitMessageConsumerMapBinder.addBinding("queue_entry_member_confirm_hero_selection").to(QueueEntryMemberConfirmRabbitConsumer.class).in(Singleton.class);
    }
}

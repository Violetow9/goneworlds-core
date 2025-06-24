package com.goneworlds.core.agora.hero.selection.select.primary;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectPrimaryHeroProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(SelectPrimaryHeroStrategy.class).to(AstraeusSelectPrimaryHeroStrategy.class).in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        rabbitMessageConsumerMapBinder.addBinding("queue_entry_member_select_primary_hero").to(MemberSelectPrimaryHeroRabbitConsumer.class).in(Singleton.class);
    }
}

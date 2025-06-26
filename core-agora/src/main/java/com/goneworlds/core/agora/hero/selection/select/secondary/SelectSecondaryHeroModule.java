package com.goneworlds.core.agora.hero.selection.select.secondary;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectSecondaryHeroModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(SelectSecondaryHeroStrategy.class)
                .to(AstraeusSelectSecondaryHeroStrategy.class)
                .in(Singleton.class);

        bind(SelectSecondaryHeroService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(SelectSecondaryHeroEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("queue_entry_member_select_secondary_hero")
                .to(MemberSelectSecondaryHeroRabbitConsumer.class)
                .in(Singleton.class);
    }
}

package com.goneworlds.core.agora.hero.selection.select.primary;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectPrimaryHeroModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(SelectPrimaryHeroStrategy.class)
                .to(AstraeusSelectPrimaryHeroStrategy.class)
                .in(Singleton.class);

        bind(SelectPrimaryHeroService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(SelectPrimaryHeroEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("queue_entry_member_select_primary_hero")
                .to(MemberSelectPrimaryHeroRabbitConsumer.class)
                .in(Singleton.class);
    }
}

package com.goneworlds.core.agora.hero.selection.select;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectHeroModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(SelectHeroPriorityMapper.class)
                .in(Singleton.class);

        bind(SelectHeroStrategy.class)
                .to(AstraeusSelectHeroStrategy.class)
                .in(Singleton.class);

        bind(SelectHeroService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(SelectHeroEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("queue_entry_member_select_hero")
                .to(MemberSelectHeroRabbitConsumer.class)
                .in(Singleton.class);
    }
}

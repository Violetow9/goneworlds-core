package com.goneworlds.core.agora.hero.selection.confirm;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionConfirmModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroSelectionConfirmStrategy.class)
                .to(AstraeusHeroSelectionConfirmStrategy.class)
                .in(Singleton.class);

        bind(HeroSelectionConfirmService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(HeroSelectionConfirmEventListener.class)
                .in(Singleton.class);
        
        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("queue_entry_member_confirm_hero_selection")
                .to(QueueEntryMemberConfirmRabbitConsumer.class)
                .in(Singleton.class);
    }
}

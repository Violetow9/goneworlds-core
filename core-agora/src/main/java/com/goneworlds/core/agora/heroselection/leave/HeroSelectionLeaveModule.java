package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.agora.heroselection.join.HeroSelectionJoinEventListener;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionLeaveModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroSelectionLeaveService.class)
                .in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder
                .addBinding()
                .to(HeroSelectionJoinEventListener.class)
                .in(Singleton.class);
        listenerMultibinder
                .addBinding()
                .to(AstraeusHeroSelectionLeaveListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("queue_entry_member_leave_hero_selection")
                .to(QueueEntryMemberLeaveRabbitConsumer.class)
                .in(Singleton.class);
    }
}

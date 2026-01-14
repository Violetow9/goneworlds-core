package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 10/01/2026
 */

public class IdlingProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(AstraeusGameCreationFailedListener.class);
        
        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("game_creation")
                .to(IdlingRabbitConsumer.class);
    }
}

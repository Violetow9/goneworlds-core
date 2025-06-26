package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.core.daemon.phase.*;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.ProvidesIntoMap;
import com.google.inject.multibindings.ProvidesIntoSet;

import java.util.List;
import java.util.Set;

/**
 * Created by Violetow9 on 21/05/2025
 */

public class IdlingModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(IdlingPreventionListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("game_creation")
                .to(IdlingRabbitConsumer.class)
                .in(Singleton.class);
    }

    @ProvidesIntoSet
    @Singleton
    @IdlingBinding
    public PhaseObserver provideListenerObserver(
            ListenerRegistrationService listenerRegistrationService,
            IdlingPreventionListener idlingPreventionListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(idlingPreventionListener)
        );
    }

    @ProvidesIntoMap
    @PhaseKey(Phase.IDLING)
    public PhaseObserver provideIdlingPhaseObserver(
            @IdlingBinding Set<PhaseObserver> endingPhaseObservers
    ) {
        return new CompositePhaseObserver(endingPhaseObservers);
    }
}

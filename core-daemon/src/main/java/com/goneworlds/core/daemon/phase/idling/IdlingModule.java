package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.common.CoreEnvironment;
import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.core.daemon.phase.*;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoMap;
import com.google.inject.multibindings.ProvidesIntoSet;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Listener;

import java.util.List;
import java.util.Set;

/**
 * Created by Violetow9 on 21/05/2025
 */

@RequiredArgsConstructor
public class IdlingModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        bind(IdlingPreventionListener.class);
        bind(GameCreationEventListener.class);

        if (this.environment.isProd()) {
            Multibinder.newSetBinder(binder(), Listener.class)
                    .addBinding()
                    .to(AstraeusGameCreationFailedListener.class);

            MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                    .addBinding("game_creation")
                    .to(IdlingRabbitConsumer.class);
        } else {
            Multibinder.newSetBinder(binder(), PostLoadTask.class)
                    .addBinding()
                    .to(FakeGameCreationTask.class)
                    .in(Singleton.class);
        }
    }

    @ProvidesIntoSet
    @Singleton
    @IdlingBinding
    public PhaseObserver provideListenerObserver(
            ListenerRegistrationService listenerRegistrationService,
            IdlingPreventionListener idlingPreventionListener,
            GameCreationEventListener gameCreationEventListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(idlingPreventionListener, gameCreationEventListener)
        );
    }

    @ProvidesIntoMap
    @PhaseKey(Phase.IDLING)
    public PhaseObserver provideIdlingPhaseObserver(
            @IdlingBinding Set<PhaseObserver> idlingPhaseObservers
    ) {
        return new CompositePhaseObserver(idlingPhaseObservers);
    }
}

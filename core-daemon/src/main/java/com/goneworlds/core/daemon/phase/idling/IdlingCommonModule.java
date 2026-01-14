package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.daemon.phase.*;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.ProvidesIntoMap;
import com.google.inject.multibindings.ProvidesIntoSet;

import java.util.List;
import java.util.Set;

/**
 * Created by Violetow9 on 21/05/2025
 */

public class IdlingCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(IdlingPreventionListener.class);
        bind(GameCreationEventListener.class);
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

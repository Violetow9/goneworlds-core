package com.goneworlds.core.daemon.phase.terminated;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.daemon.phase.*;
import com.goneworlds.core.daemon.phase.*;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.ProvidesIntoMap;
import com.google.inject.multibindings.ProvidesIntoSet;

import java.util.List;
import java.util.Set;

/**
 * Created by Violetow9 on 26/01/2025
 */

public class TerminatedCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(TerminatedPreventionListener.class)
                .in(Singleton.class);
    }

    @ProvidesIntoSet
    @Singleton
    @TerminatedBinding
    public PhaseObserver provideListenerObserver(
            ListenerRegistrationService listenerRegistrationService,
            TerminatedPreventionListener terminatedPreventionListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(terminatedPreventionListener)
        );
    }

    @ProvidesIntoMap
    @PhaseKey(Phase.TERMINATED)
    public PhaseObserver provideIdlingPhaseObserver(
            @TerminatedBinding Set<PhaseObserver> endingPhaseObservers
    ) {
        return new CompositePhaseObserver(endingPhaseObservers);
    }
}

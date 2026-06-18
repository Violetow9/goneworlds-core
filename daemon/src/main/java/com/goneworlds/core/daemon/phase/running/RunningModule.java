package com.goneworlds.core.daemon.phase.running;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.daemon.phase.*;
import com.goneworlds.core.daemon.player.GamePlayerPrepareStrategy;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoMap;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.event.Listener;

import java.util.ArrayList;
import java.util.Set;

/**
 * Created by Violetow9 on 22/06/2024
 */

public class RunningModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder<PhaseObserver> phaseObserverMultibinder = Multibinder.newSetBinder(
                binder(), PhaseObserver.class, RunningBinding.class
        );
        bind(GamePlayerPrepareStrategy.class)
                .annotatedWith(RunningBinding.class)
                .to(RunningPlayerPrepareStrategy.class);
        phaseObserverMultibinder.addBinding().to(BroadcastMessageRunningPhaseObserver.class);
        phaseObserverMultibinder.addBinding().to(PreparePlayerRunningPhaseObserver.class);
        phaseObserverMultibinder.addBinding().to(UnloadWorldStartingPhaseObserver.class);

        Multibinder.newSetBinder(binder(), Listener.class, RunningBinding.class)
                .addBinding()
                .to(RunningPreventionListener.class);
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideEventListenerPhaseObserver(
            ListenerRegistrationService listenerRegistrationService,
            @RunningBinding Set<Listener> listeners
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                new ArrayList<>(listeners)
        );
    }

    @ProvidesIntoMap
    @PhaseKey(Phase.RUNNING)
    public PhaseObserver provideRunningPhaseObserver(
            @RunningBinding Set<PhaseObserver> runningPhaseObservers
    ) {
        return new CompositePhaseObserver(runningPhaseObservers);
    }
}


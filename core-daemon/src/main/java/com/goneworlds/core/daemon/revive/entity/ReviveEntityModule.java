package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.daemon.phase.PhaseListenerObserver;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;

import java.util.List;

public class ReviveEntityModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ReviveEntitySpawner.class).to(ArmorStandReviveEntitySpawner.class);
        bind(ReviveEntityRepository.class);
        bind(ReviveEntityService.class);

        Multibinder.newSetBinder(binder(), PhaseObserver.class, RunningBinding.class)
                .addBinding()
                .to(ReviveEntityPhaseObserver.class);
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideReviveEntityInteractListenerObserver(
            ListenerRegistrationService listenerRegistrationService,
            ReviveEntityInteractListener reviveEntityInteractListener,
            ReviveEntityPreventionListener reviveEntityPreventionListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(reviveEntityInteractListener, reviveEntityPreventionListener)
        );
    }
}

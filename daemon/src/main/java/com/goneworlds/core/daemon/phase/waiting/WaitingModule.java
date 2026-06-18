package com.goneworlds.core.daemon.phase.waiting;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.daemon.phase.*;
import com.goneworlds.core.daemon.phase.waiting.player.WaitingPlayerCheckTask;
import com.goneworlds.core.daemon.phase.waiting.player.WaitingPlayerModule;
import com.goneworlds.core.daemon.phase.waiting.teleportation.WaitingTeleportationModule;
import com.goneworlds.core.daemon.player.GamePlayerPrepareStrategy;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoMap;
import com.google.inject.multibindings.ProvidesIntoSet;

import java.util.List;
import java.util.Set;

/**
 * Created by Violetow9 on 24/01/2025
 */

public class WaitingModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new WaitingTeleportationModule());
        install(new WaitingPlayerModule());

        Multibinder<PhaseObserver> phaseObserverMultibinder = Multibinder.newSetBinder(
                binder(),
                PhaseObserver.class,
                WaitingBinding.class
        );
        phaseObserverMultibinder.addBinding().to(WaitingScoreboardObserver.class);
        phaseObserverMultibinder.addBinding().to(AstraeusWaitingPhaseObserver.class);

        bind(GamePlayerPrepareStrategy.class)
                .annotatedWith(WaitingBinding.class)
                .to(WaitingPlayerPrepareStrategy.class);
    }

    @ProvidesIntoSet
    @Singleton
    @WaitingBinding
    public PhaseObserver provideListenerObserver(
            ListenerRegistrationService listenerRegistrationService,
            WaitingPreventionListener waitingPreventionListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(waitingPreventionListener)
        );
    }

    @ProvidesIntoSet
    @Singleton
    @WaitingBinding
    public PhaseObserver provideWaitingPhaseTimer(
            TaskService taskService,
            PhaseConfig phaseConfig,
            WaitingPlayerCheckTask waitingPlayerCheckTask
    ) {
        Timer timer = taskService.newTimer(
                waitingPlayerCheckTask,
                20,
                phaseConfig.waiting().maxWaitTimeInSeconds()
        );
        return new TimerPhaseObserver(timer);
    }

    @ProvidesIntoMap
    @PhaseKey(Phase.WAITING)
    public PhaseObserver provideWaitingPhaseObserver(
            @WaitingBinding Set<PhaseObserver> waitingPhaseObservers
    ) {
        return new CompositePhaseObserver(waitingPhaseObservers);
    }
}

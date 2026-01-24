package com.goneworlds.core.daemon.phase.starting;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.daemon.map.lobby.LobbyMapModule;
import com.goneworlds.core.daemon.phase.*;
import com.goneworlds.core.daemon.phase.starting.bossbar.StartingBossbarCountdownHandler;
import com.goneworlds.core.daemon.phase.starting.bossbar.StartingBossbarModule;
import com.goneworlds.core.daemon.phase.starting.countdown.StartingCountdownHandler;
import com.goneworlds.core.daemon.phase.starting.countdown.StartingCountdownTask;
import com.goneworlds.core.daemon.phase.starting.countdown.TitleStartingCountdownHandler;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoMap;
import com.google.inject.multibindings.ProvidesIntoSet;

import java.util.List;
import java.util.Set;

/**
 * Created by Violetow9 on 22/06/2024
 */

public class StartingModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new StartingBossbarModule());
        install(new LobbyMapModule());

        Multibinder<StartingCountdownHandler> startingCountdownHandlerMultibinder = Multibinder.newSetBinder(
                binder(),
                StartingCountdownHandler.class
        );
        startingCountdownHandlerMultibinder.addBinding().to(StartingBossbarCountdownHandler.class);
        startingCountdownHandlerMultibinder.addBinding().to(TitleStartingCountdownHandler.class);

        bind(StartingCountdownTask.class);

        Multibinder<PhaseObserver> phaseObserverMultibinder = Multibinder.newSetBinder(binder(), PhaseObserver.class, StartingBinding.class);
        phaseObserverMultibinder.addBinding().to(TeamSpawnStartingPhaseObserver.class);
    }

    @ProvidesIntoSet
    @Singleton
    @StartingBinding
    public PhaseObserver provideTimerObserver(
            TaskService taskService,
            PhaseConfig phaseConfig,
            StartingCountdownTask startingCountdownTask
    ) {
        Timer timer = taskService.newTimer(
                startingCountdownTask,
                20,
                phaseConfig.starting().secondsBeforeStart()
        );
        return new TimerPhaseObserver(timer);
    }

    @ProvidesIntoSet
    @Singleton
    @StartingBinding
    public PhaseObserver provideListenerObserver(
            ListenerRegistrationService listenerRegistrationService,
            StartingPreventionListener startingPreventionListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(startingPreventionListener)
        );
    }

    @ProvidesIntoMap
    @PhaseKey(Phase.STARTING)
    public PhaseObserver provideStartingPhaseObserver(
            @StartingBinding Set<PhaseObserver> startingPhaseObservers
    ) {
        return new CompositePhaseObserver(startingPhaseObservers);
    }
}


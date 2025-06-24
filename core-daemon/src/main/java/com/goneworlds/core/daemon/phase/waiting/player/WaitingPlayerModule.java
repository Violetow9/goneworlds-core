package com.goneworlds.core.daemon.phase.waiting.player;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.daemon.phase.PhaseListenerObserver;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.TimerPhaseObserver;
import com.goneworlds.core.daemon.phase.waiting.WaitingBinding;
import com.goneworlds.core.daemon.phase.waiting.WaitingConfig;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.ProvidesIntoSet;
import com.google.inject.name.Named;

import java.util.List;

/**
 * Created by Violetow9 on 5/19/25
 */

public class WaitingPlayerModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(WaitingPlayerCheckTask.class)
                .in(Singleton.class);

        bind(WaitingPlayerLoginListener.class)
                .in(Singleton.class);

        bind(WaitingPlayerJoinListener.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    @Named("WaitingCountdownTimer")
    public Timer provideWaitingCountdownTimer(
            TaskService taskService,
            WaitingPlayerCheckTask waitingPlayerCheckTask,
            WaitingConfig waitingConfig
    ) {
        return taskService.newTimer(
                waitingPlayerCheckTask,
                20,
                waitingConfig.maxWaitTimeInSeconds()
        );
    }

    @ProvidesIntoSet
    @Singleton
    @Named("WaitingCountdownTimer")
    public PhaseObserver provideWaitingCountdownPhaseObserver(
            @Named("WaitingCountdownTimer") Timer timer
    ) {
        return new TimerPhaseObserver(timer);
    }

    @ProvidesIntoSet
    @Singleton
    @WaitingBinding
    public PhaseObserver provideWaitingPlayerListenerPhaseObserver(
            ListenerRegistrationService listenerRegistrationService,
            WaitingPlayerJoinListener waitingPlayerJoinListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(waitingPlayerJoinListener)
        );
    }
}

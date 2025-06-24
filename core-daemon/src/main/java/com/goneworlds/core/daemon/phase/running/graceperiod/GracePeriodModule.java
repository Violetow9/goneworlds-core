package com.goneworlds.core.daemon.phase.running.graceperiod;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.TimerPhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.goneworlds.core.daemon.phase.running.RunningConfig;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 24/05/2025
 */

public class GracePeriodModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GracePeriodListener.class)
                .in(Singleton.class);
        
        bind(GracePeriodCountdownTask.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class, RunningBinding.class)
                .addBinding()
                .to(GracePeriodListener.class)
                .in(Singleton.class);
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideGracePeriodTimerPhaseObserver(
            TaskService taskService,
            RunningConfig runningConfig,
            GracePeriodCountdownTask gracePeriodCountdownTask
    ) {
        Timer timer = taskService.newTimer(
                gracePeriodCountdownTask,
                20,
                runningConfig.secondsBeforePvP()
        );
        return new TimerPhaseObserver(timer);
    }
}

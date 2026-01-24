package com.goneworlds.core.daemon.revive.progression;

import com.goneworlds.core.bukkit.scheduler.RepeatingTask;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.RepeatingTaskPhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.goneworlds.core.daemon.revive.area.ReviveAreaObserver;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;

public class ReviveProgressionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ReviveProgressionService.class);
        bind(ReviveProgressionTask.class);

        Multibinder.newSetBinder(binder(), ReviveAreaObserver.class)
                .addBinding()
                .to(ReviveProgressionAreaLeaveObserver.class);

        Multibinder.newSetBinder(binder(), ReviveProgressionObserver.class)
                .addBinding()
                .to(SendMessageReviveProgressionObserver.class);
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideReviveProgressionTask(
            TaskService taskService,
            PhaseConfig phaseConfig,
            ReviveProgressionTask reviveProgressionTask
    ) {
        RepeatingTask task = taskService.newRepeatingTask(
                reviveProgressionTask,
                phaseConfig.running().revive().tickInterval()
        );
        return new RepeatingTaskPhaseObserver(task);
    }
}

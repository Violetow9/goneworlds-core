package com.goneworlds.core.daemon.phase.running.revive.area.scan;

import com.goneworlds.core.bukkit.scheduler.RepeatingTask;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.RepeatingTaskPhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.goneworlds.core.daemon.phase.running.revive.area.ReviveAreaConfig;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.ProvidesIntoSet;

import java.util.HashMap;

/**
 * Created by Violetow9 on 4/3/25
 */

public class ReviveAreaScanModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ReviveAreaScanTask.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public ReviveAreaScanRepository provideReviveAreaScanRepository() {
        return new InMemoryReviveAreaScanRepository(new HashMap<>());
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideReviveAreaScanTaskGamePhaseHandler(
            TaskService taskService,
            ReviveAreaConfig reviveAreaConfig,
            ReviveAreaScanTask reviveAreaCheckTask
    ) {
        RepeatingTask task = taskService.newRepeatingTask(
                reviveAreaCheckTask,
                reviveAreaConfig.checkIntervalInMillis()
        );
        return new RepeatingTaskPhaseObserver(task);
    }
}

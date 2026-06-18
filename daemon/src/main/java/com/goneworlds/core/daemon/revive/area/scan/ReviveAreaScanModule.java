package com.goneworlds.core.daemon.revive.area.scan;

import com.goneworlds.core.bukkit.scheduler.RepeatingTask;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.RepeatingTaskPhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.ProvidesIntoSet;

import java.util.List;

/**
 * Created by Violetow9 on 4/3/25
 */

public class ReviveAreaScanModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ReviveAreaScanRepository.class).to(InMemoryReviveAreaScanRepository.class);
        bind(ReviveAreaScanner.class);
        bind(ReviveAreaScanService.class);
        bind(ReviveAreaScanTask.class);
        bind(OnlinePlayerReviveAreaScanEntityFilter.class);
        bind(AlivePlayerReviveAreaScanEntityFilter.class);
    }

    @Provides
    @Singleton
    public ReviveAreaScanEntityFilter provideScanEntityFilter(
            OnlinePlayerReviveAreaScanEntityFilter onlinePlayerReviveAreaScanEntityFilter,
            AlivePlayerReviveAreaScanEntityFilter alivePlayerReviveAreaScanEntityFilter
    ) {
        return new CompositeReviveAreaScanEntityFilter(List.of(
                onlinePlayerReviveAreaScanEntityFilter,
                alivePlayerReviveAreaScanEntityFilter
        ));
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideReviveAreaScanTaskGamePhaseHandler(
            TaskService taskService,
            PhaseConfig phaseConfig,
            ReviveAreaScanTask reviveAreaCheckTask
    ) {
        RepeatingTask task = taskService.newRepeatingTask(
                reviveAreaCheckTask,
                phaseConfig.running().revive().area().checkIntervalInMillis()
        );
        return new RepeatingTaskPhaseObserver(task);
    }
}

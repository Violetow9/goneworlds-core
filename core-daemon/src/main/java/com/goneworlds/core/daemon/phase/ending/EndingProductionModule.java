package com.goneworlds.core.daemon.phase.ending;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.TimerPhaseObserver;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.ProvidesIntoSet;

/**
 * Created by Violetow9 on 23/06/2024
 */

public class EndingProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(SendToHubEndingCountdownTask.class)
                .in(Singleton.class);
    }

    @ProvidesIntoSet
    @Singleton
    @EndingBinding
    public PhaseObserver provideEndingPhaseObserver(
            TaskService taskService,
            EndingConfig endingConfig,
            SendToHubEndingCountdownTask endingGameTask
    ) {
        Timer timer = taskService.newTimer(
                endingGameTask,
                20,
                endingConfig.secondsBeforeTeleportationToLobbyServer()
        );
        return new TimerPhaseObserver(timer);
    }
}

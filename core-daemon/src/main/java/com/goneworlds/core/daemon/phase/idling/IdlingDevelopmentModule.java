package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.daemon.phase.PhaseService;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.ProvidesIntoSet;

/**
 * Created by Violetow9 on 10/01/2026
 */

public class IdlingDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {

    }

    @ProvidesIntoSet
    @Singleton
    public PostLoadTask provideIdlingPostLoadTask(
            TaskService taskService,
            PhaseService phaseService
    ) {
        return () -> {
//            taskService.newSyncDelayedTask(() -> {
//                List<Team> teams = creationMessage.getTeamsList()
//                        .stream()
//                        .map(this.teamMapper::fromCreation)
//                        .toList();
//                this.teamRepository.saveAll(teams);
//                this.phaseService.changePhase(Phase.WAITING);
//            }, 10);
        };
    }
}

package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.daemon.phase.Phase;
import com.goneworlds.core.daemon.phase.PhaseService;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamMapper;
import com.goneworlds.core.daemon.team.TeamRepository;
import com.goneworlds.proto.game.CreationTeam;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.ProvidesIntoSet;

import java.util.List;

/**
 * Created by Violetow9 on 21/05/2025
 */

public class IdlingDevelopmentModule extends AbstractModule {

    @ProvidesIntoSet
    @Singleton
    public PostLoadTask provideIdlingPostLoadTask(
            PhaseService phaseService,
            TeamMapper teamMapper,
            TeamRepository teamRepository
    ) {
        return () -> {
            CreationTeam.Member wimagatee = CreationTeam.Member.newBuilder()
                    .setId("9787e53f-f95c-4ecd-93d4-fd1dfb3c3c23")
                    .setName("Wimagatee")
                    .build();
            List<CreationTeam> creationTeams = List.of(
                    CreationTeam.newBuilder()
                            .setLeader(wimagatee)
                            .addAllMembers(List.of(wimagatee))
                            .build()
            );
            List<Team> teams = creationTeams.stream().map(teamMapper::fromCreation).toList();
            teamRepository.saveAll(teams);
            phaseService.changePhase(Phase.WAITING);
        };
    }
}

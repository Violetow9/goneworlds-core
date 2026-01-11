package com.goneworlds.core.daemon.phase.starting.countdown;

import com.goneworlds.core.bukkit.scheduler.CountdownTask;
import com.goneworlds.core.daemon.cancel.CancelReason;
import com.goneworlds.core.daemon.cancel.CancelService;
import com.goneworlds.core.daemon.phase.Phase;
import com.goneworlds.core.daemon.phase.PhaseService;
import com.goneworlds.core.daemon.phase.starting.StartingConfig;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.Set;

/**
 * Created by Violetow9 on 4/29/25
 */

@Singleton
public class StartingCountdownTask implements CountdownTask {
    private final CancelService cancelService;
    private final PhaseService phaseService;
    private final TeamService teamService;
    private final StartingConfig startingConfig;
    private final Set<StartingCountdownHandler> startingCountdownHandlers;

    @Inject
    public StartingCountdownTask(
            CancelService cancelService,
            PhaseService phaseService,
            TeamService teamService,
            StartingConfig startingConfig,
            Set<StartingCountdownHandler> startingCountdownHandlers
    ) {
        this.cancelService = cancelService;
        this.phaseService = phaseService;
        this.teamService = teamService;
        this.startingConfig = startingConfig;
        this.startingCountdownHandlers = startingCountdownHandlers;
    }

    @Override
    public void onTick(int tick) {
        int onlinePlayers = 0;
        for (Team team : this.teamService.getTeams().alive()) {
            onlinePlayers += team.players().alive().online().count();
        }

        if (onlinePlayers < this.startingConfig.requiredPlayersToStart()) {
            this.cancelService.cancelGame(CancelReason.NOT_ENOUGH_PLAYERS);
            return;
        }

        for (StartingCountdownHandler startingCountdownHandler : this.startingCountdownHandlers) {
            startingCountdownHandler.onTick(tick);
        }
    }

    @Override
    public void complete() {
        for (StartingCountdownHandler startingCountdownHandler : this.startingCountdownHandlers) {
            startingCountdownHandler.onComplete();
        }

        this.phaseService.changePhase(Phase.RUNNING);
    }

}

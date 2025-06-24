package com.goneworlds.core.daemon.phase.running.elimination;

import com.goneworlds.core.daemon.team.Team;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 01/02/2025
 */

@RequiredArgsConstructor
public class TeamEliminationExecutor implements EliminationExecutor {
    private final Team team;
    private final EliminationExecutor delegate;

    @Override
    public void execute() {
        if (this.team.isAlive()) {
            return;
        }
        this.delegate.execute();
    }
}

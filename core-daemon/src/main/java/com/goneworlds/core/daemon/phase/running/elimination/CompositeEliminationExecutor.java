package com.goneworlds.core.daemon.phase.running.elimination;

import lombok.RequiredArgsConstructor;

import java.util.List;

/**
 * Created by Violetow9 on 31/01/2025
 */

@RequiredArgsConstructor
public class CompositeEliminationExecutor implements EliminationExecutor {
    private final List<EliminationExecutor> executors;

    @Override
    public void execute() {
        for (EliminationExecutor executor : this.executors) {
            executor.execute();
        }
    }
}

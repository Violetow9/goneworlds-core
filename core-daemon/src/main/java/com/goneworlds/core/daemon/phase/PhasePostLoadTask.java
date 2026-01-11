package com.goneworlds.core.daemon.phase;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 24/01/2025
 */

@Singleton
public class PhasePostLoadTask implements PostLoadTask {
    private final PhaseService phaseService;

    @Inject
    public PhasePostLoadTask(PhaseService phaseService) {
        this.phaseService = phaseService;
    }

    @Override
    public void run() {
        this.phaseService.changePhase(Phase.IDLING);
    }
}

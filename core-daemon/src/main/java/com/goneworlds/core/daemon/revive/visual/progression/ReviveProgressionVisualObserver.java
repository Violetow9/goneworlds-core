package com.goneworlds.core.daemon.revive.visual.progression;

import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.progression.ReviveProgressionObserver;
import com.goneworlds.core.daemon.revive.visual.area.ReviveAreaVisualService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

@Singleton
public class ReviveProgressionVisualObserver implements ReviveProgressionObserver {

    private final ReviveAreaVisualService areaVisualService;
    private final ReviveTargetVisualService targetVisualService;
    private final int requiredTicksToRevive;

    @Inject
    public ReviveProgressionVisualObserver(
            ReviveAreaVisualService areaVisualService,
            ReviveTargetVisualService targetVisualService,
            PhaseConfig phaseConfig
    ) {
        this.areaVisualService = areaVisualService;
        this.targetVisualService = targetVisualService;
        this.requiredTicksToRevive = phaseConfig.running().revive().requiredTicksToRevive();
    }

    @Override
    public void onProgressionUpdated(@NotNull ReviveEntry entry) {
        float progressRatio = (float) entry.progression().get() / requiredTicksToRevive;

        // Update area effect
        areaVisualService.onReviveProgressionUpdated(entry, progressRatio);

        // Update target player effect
        targetVisualService.updateProgress(entry.target(), progressRatio);
    }

    @Override
    public void onProgressionStopped(@NotNull ReviveEntry entry) {
        areaVisualService.onReviveProgressionStopped(entry);
        targetVisualService.stopEffect(entry.target());
    }
}
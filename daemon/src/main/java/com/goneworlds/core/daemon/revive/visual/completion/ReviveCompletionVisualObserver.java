package com.goneworlds.core.daemon.revive.visual.completion;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveObserver;
import com.goneworlds.core.daemon.revive.visual.progression.ReviveTargetVisualService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

@Singleton
public class ReviveCompletionVisualObserver implements ReviveObserver {

    private final ReviveTargetVisualService targetVisualService;

    @Inject
    public ReviveCompletionVisualObserver(ReviveTargetVisualService targetVisualService) {
        this.targetVisualService = targetVisualService;
    }

    @Override
    public void onRevive(@NotNull GamePlayer gamePlayer) {
        // Trigger the 3-second celebration effect
        targetVisualService.completeEffect(gamePlayer);
    }
}
package com.goneworlds.core.daemon.phase.running.revive.display;

import com.goneworlds.core.daemon.phase.running.revive.area.ReviveArea;
import com.goneworlds.core.daemon.phase.running.revive.area.ReviveAreaEnterObserver;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 2/25/25
 */

public class ReviveDisplayAreaEnterObserver implements ReviveAreaEnterObserver {
    private final ReviveDisplaySender reviveDisplaySender;

    @Inject
    public ReviveDisplayAreaEnterObserver(ReviveDisplaySender reviveDisplaySender) {
        this.reviveDisplaySender = reviveDisplaySender;
    }

    @Override
    public void onEnter(@NotNull ReviveArea area, @NotNull UUID playerId) {
        this.reviveDisplaySender.sendDisplay(area, playerId);
    }
}

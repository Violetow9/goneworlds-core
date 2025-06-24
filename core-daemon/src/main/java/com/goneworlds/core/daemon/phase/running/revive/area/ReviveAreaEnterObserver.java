package com.goneworlds.core.daemon.phase.running.revive.area;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 2/25/25
 */

public interface ReviveAreaEnterObserver {
    void onEnter(@NotNull ReviveArea area, @NotNull UUID playerId);
}

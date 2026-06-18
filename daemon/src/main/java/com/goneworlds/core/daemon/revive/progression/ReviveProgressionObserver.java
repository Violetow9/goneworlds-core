package com.goneworlds.core.daemon.revive.progression;

import com.goneworlds.core.daemon.revive.ReviveEntry;
import org.jetbrains.annotations.NotNull;

public interface ReviveProgressionObserver {
    void onProgressionUpdated(@NotNull ReviveEntry entry);

    void onProgressionStopped(@NotNull ReviveEntry entry);
}
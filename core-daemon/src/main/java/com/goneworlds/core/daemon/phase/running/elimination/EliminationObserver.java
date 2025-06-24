package com.goneworlds.core.daemon.phase.running.elimination;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 31/01/2025
 */

public interface EliminationObserver {
    void onElimination(@NotNull Elimination elimination);
}

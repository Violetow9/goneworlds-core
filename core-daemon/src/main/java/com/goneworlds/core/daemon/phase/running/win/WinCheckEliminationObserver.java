package com.goneworlds.core.daemon.phase.running.win;

import com.goneworlds.core.daemon.phase.running.elimination.Elimination;
import com.goneworlds.core.daemon.phase.running.elimination.EliminationObserver;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/01/2025
 */

public class WinCheckEliminationObserver implements EliminationObserver {
    private final WinService winService;

    @Inject
    public WinCheckEliminationObserver(WinService winService) {
        this.winService = winService;
    }

    @Override
    public void onElimination(@NotNull Elimination elimination) {
        this.winService.checkWin();
    }
}

package com.goneworlds.core.daemon.win;

import com.goneworlds.core.daemon.elimination.Elimination;
import com.goneworlds.core.daemon.elimination.EliminationObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/01/2025
 */

@Singleton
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

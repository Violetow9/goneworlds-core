package com.goneworlds.core.daemon.win;

import com.goneworlds.core.daemon.phase.Phase;
import com.goneworlds.core.daemon.phase.PhaseService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 24/05/2025
 */

@Singleton
public class ChangePhaseWinListener implements Listener {
    private final PhaseService phaseService;

    @Inject
    public ChangePhaseWinListener(PhaseService phaseService) {
        this.phaseService = phaseService;
    }

    @EventHandler
    public void onWin(WinEvent event) {
        this.phaseService.changePhase(Phase.ENDING);
    }
}

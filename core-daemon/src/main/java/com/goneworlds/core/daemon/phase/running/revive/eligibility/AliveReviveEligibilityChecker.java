package com.goneworlds.core.daemon.phase.running.revive.eligibility;

import com.goneworlds.core.daemon.phase.running.eliminated.EliminatedService;
import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/10/25
 */

@RequiredArgsConstructor
public class AliveReviveEligibilityChecker implements ReviveEligibilityChecker {
    private final EliminatedService eliminatedService;

    @Override
    public boolean canRevive(@NotNull GamePlayer gamePlayer) {
        return !this.eliminatedService.isEliminated(gamePlayer.id());
    }
}

package com.goneworlds.daemon.phase.running.revive.eligibility;

import com.goneworlds.daemon.phase.running.eliminated.EliminatedService;
import com.goneworlds.daemon.player.GamePlayer;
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

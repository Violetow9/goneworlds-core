package com.goneworlds.core.daemon.revive.eligibility;

import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/10/25
 */

@Singleton
public class AliveReviveEligibilityChecker implements ReviveEligibilityChecker {
    private final EliminatedService eliminatedService;

    @Inject
    public AliveReviveEligibilityChecker(EliminatedService eliminatedService) {
        this.eliminatedService = eliminatedService;
    }

    @Override
    public boolean canRevive(@NotNull ReviveEntry entry) {
        return !this.eliminatedService.isEliminated(entry.initiator().id());
    }
}

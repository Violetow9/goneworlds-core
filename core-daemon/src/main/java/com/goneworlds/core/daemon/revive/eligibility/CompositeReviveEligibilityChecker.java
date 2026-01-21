package com.goneworlds.core.daemon.revive.eligibility;

import com.goneworlds.core.daemon.revive.ReviveEntry;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 2/10/25
 */

@RequiredArgsConstructor
public class CompositeReviveEligibilityChecker implements ReviveEligibilityChecker {
    private final List<ReviveEligibilityChecker> reviveEligibilityCheckers;

    @Override
    public boolean canRevive(@NotNull ReviveEntry entry) {
        for (ReviveEligibilityChecker reviveEligibilityChecker : this.reviveEligibilityCheckers) {
            if (!reviveEligibilityChecker.canRevive(entry)) {
                return false;
            }
        }
        return true;
    }
}

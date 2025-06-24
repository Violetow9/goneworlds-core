package com.goneworlds.core.daemon.phase.running.revive.eligibility;

import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/10/25
 */

public interface ReviveEligibilityChecker {
    boolean canRevive(@NotNull GamePlayer gamePlayer);
}

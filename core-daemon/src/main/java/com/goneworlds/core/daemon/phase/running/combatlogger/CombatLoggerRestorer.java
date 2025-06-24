package com.goneworlds.core.daemon.phase.running.combatlogger;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/29/25
 */

public interface CombatLoggerRestorer {
    void restore(@NotNull CombatLogger combatLogger);
}

package com.goneworlds.core.daemon.phase.running.combatlogger;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 16/02/2025
 */

public interface CombatLoggerEntityFactory {
    @NotNull CombatLoggerEntity createCombatLoggerEntity(@NotNull CombatLoggerSource source);
}

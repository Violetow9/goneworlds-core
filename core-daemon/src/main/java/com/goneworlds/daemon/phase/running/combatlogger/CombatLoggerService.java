package com.goneworlds.daemon.phase.running.combatlogger;

import com.goneworlds.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 15/02/2025
 */

public interface CombatLoggerService {
    void createCombatLogger(@NotNull CombatLoggerSource source, @NotNull GamePlayer gamePlayer);

    void removeCombatLogger(@NotNull CombatLoggerRestorer combatLoggerRestorer, @NotNull CombatLogger combatLogger);
}

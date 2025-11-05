package com.goneworlds.core.daemon.combatlogger;

import org.bukkit.entity.Entity;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 15/02/2025
 */

public interface CombatLoggerEntitySpawner<T extends Entity> {
    @NotNull T spawnCombatLogger(@NotNull CombatLoggerSource source);
}

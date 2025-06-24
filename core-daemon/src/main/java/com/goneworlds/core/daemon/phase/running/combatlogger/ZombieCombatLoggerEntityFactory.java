package com.goneworlds.core.daemon.phase.running.combatlogger;

import org.bukkit.entity.Zombie;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 16/02/2025
 */

public class ZombieCombatLoggerEntityFactory implements CombatLoggerEntityFactory {

    @Override
    public @NotNull CombatLoggerEntity createCombatLoggerEntity(@NotNull CombatLoggerSource source) {
        CombatLoggerEntitySpawner<Zombie> combatLoggerEntitySpawner = new ZombieCombatLoggerEntitySpawner();
        Zombie zombie = combatLoggerEntitySpawner.spawnCombatLogger(source);
        return new ZombieCombatLoggerEntity(zombie);
    }
}

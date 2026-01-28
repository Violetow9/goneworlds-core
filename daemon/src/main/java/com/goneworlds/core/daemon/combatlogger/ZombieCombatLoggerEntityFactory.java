package com.goneworlds.core.daemon.combatlogger;

import com.google.inject.Singleton;
import org.bukkit.entity.Zombie;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 16/02/2025
 */

@Singleton
public class ZombieCombatLoggerEntityFactory implements CombatLoggerEntityFactory {

    @Override
    public @NotNull CombatLoggerEntity createCombatLoggerEntity(@NotNull CombatLoggerSource source) {
        CombatLoggerEntitySpawner<Zombie> combatLoggerEntitySpawner = new ZombieCombatLoggerEntitySpawner();
        Zombie zombie = combatLoggerEntitySpawner.spawnCombatLogger(source);
        return new ZombieCombatLoggerEntity(zombie);
    }
}

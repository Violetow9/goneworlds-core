package com.goneworlds.core.daemon.ability.effect;

import com.goneworlds.core.daemon.ability.Ability;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public record AbilityEffectContext(
        @NotNull Player caster,
        @NotNull Ability ability,
        @NotNull Location location,
        @Nullable Entity target
) {
}

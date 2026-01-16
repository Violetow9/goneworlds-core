package com.goneworlds.core.daemon.hero;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.passive.Passives;
import org.jetbrains.annotations.NotNull;

public record Hero(
        @NotNull String id,
        @NotNull String slug,
        @NotNull String name,
        @NotNull String title,
        @NotNull String description,
        @NotNull HeroType type,
        @NotNull Kit kit,
        @NotNull Abilities abilities,
        @NotNull Passives passives
) {
}

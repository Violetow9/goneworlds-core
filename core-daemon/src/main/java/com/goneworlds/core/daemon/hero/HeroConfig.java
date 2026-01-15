package com.goneworlds.core.daemon.hero;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public record HeroConfig(
        @NotNull List<Hero> heroes
) {
}

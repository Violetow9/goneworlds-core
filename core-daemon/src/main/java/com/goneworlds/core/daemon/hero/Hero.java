package com.goneworlds.core.daemon.hero;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public record Hero(
        @NotNull String id,
        @NotNull String slug,
        @NotNull String name,
        @NotNull String description,
        @NotNull String kitId,
        @NotNull List<String> abilityIds
) {
}

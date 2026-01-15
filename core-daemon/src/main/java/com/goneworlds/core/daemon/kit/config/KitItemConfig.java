package com.goneworlds.core.daemon.kit.config;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public record KitItemConfig(
        @NotNull String material,
        @Nullable String displayName,
        @Nullable List<String> lore,
        boolean unbreakable,
        boolean droppable,
        @Nullable String abilityId
) {
}

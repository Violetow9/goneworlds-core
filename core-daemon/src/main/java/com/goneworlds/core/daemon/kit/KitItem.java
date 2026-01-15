package com.goneworlds.core.daemon.kit;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public record KitItem(
        @NotNull KitItemProvider itemProvider,
        boolean droppable,
        @Nullable String abilityId
) {
}

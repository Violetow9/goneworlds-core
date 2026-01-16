package com.goneworlds.core.daemon.kit;

import org.jetbrains.annotations.NotNull;

public record KitItem(
        @NotNull String id,
        @NotNull KitItemProvider itemProvider,
        @NotNull KitItemActionHandler actionHandler
) {
}

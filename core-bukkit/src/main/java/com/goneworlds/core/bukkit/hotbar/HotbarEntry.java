package com.goneworlds.core.bukkit.hotbar;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 9/2/25
 */

public record HotbarEntry(
        @NotNull UUID playerId,
        @NotNull Hotbar hotbar,
        @NotNull HotbarContents contents
) {
}

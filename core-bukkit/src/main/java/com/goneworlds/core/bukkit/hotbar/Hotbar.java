package com.goneworlds.core.bukkit.hotbar;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/16/24
 */

public record Hotbar(
        int heldItemSlot,
        boolean allowItemInteraction,
        @NotNull HashMapHotbarContents contents
) {
}

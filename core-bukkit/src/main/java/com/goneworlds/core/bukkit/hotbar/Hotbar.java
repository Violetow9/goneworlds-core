package com.goneworlds.core.bukkit.hotbar;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/16/24
 */

public record Hotbar(
        int heldItemSlot,
        boolean allowItemInteraction,
        @NotNull HotbarAdapter adapter
) {

    public static @NotNull Hotbar of(int heldItemSlot, boolean allowItemInteraction, @NotNull HotbarAdapter adapter) {
        return new Hotbar(heldItemSlot, allowItemInteraction, adapter);
    }

    public static @NotNull Hotbar of(@NotNull HotbarAdapter adapter) {
        return of(0, false, adapter);
    }
}

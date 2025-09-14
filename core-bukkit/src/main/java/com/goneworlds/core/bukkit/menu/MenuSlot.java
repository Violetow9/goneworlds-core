package com.goneworlds.core.bukkit.menu;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 29/06/2025
 */

public record MenuSlot(
        int row,
        int col
) {

    public static @NotNull MenuSlot of(int row, int column) {
        return new MenuSlot(row, column);
    }
}

package com.goneworlds.core.bukkit.menu;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

public record MenuSlot(int column, int row) {

    public static @NotNull MenuSlot of(int column, int row) {
        return new MenuSlot(column, row);
    }

    public int toSlot(int columns) {
        return MenuSlotConverter.convertToSlot(this.row, this.column, columns);
    }
}

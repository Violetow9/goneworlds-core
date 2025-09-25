package com.goneworlds.core.bukkit.menu;

import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 (Paquito) on 10/05/2024
 */

@RequiredArgsConstructor
public class MenuSlotConverter {
    private final int columns;

    public static int convertToSlot(int row, int column, int columns) {
        return row * columns + column;
    }

    public int convertToSlot(int row, int column) {
        return row * this.columns + column;
    }

    public int convertToRow(int slot) {
        return slot / this.columns;
    }

    public int convertToColumn(int slot) {
        return slot % this.columns;
    }
}

package com.goneworlds.core.bukkit.menu;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record Menu(
        int size,
        int columns,
        int rows
) {
    void add(@NotNull MenuButton button);

    void set(int row, int column, @NotNull MenuButton button);

    void setRow(int row, @NotNull MenuButton button);

    void setColumn(int column, @NotNull MenuButton button);

    void setRectangle(int fromSlot, int toSlot, @NotNull MenuButton button);

    void setRectangle(int fromRow, int fromColumn, int toRow, int toColumn, @NotNull MenuButton button);

    void setBorders(@NotNull MenuButton button);

    void set(int slot, @NotNull MenuButton button);

    void setAll(@NotNull MenuButton button);

    void fill(@NotNull MenuFiller filler);

    void fillAll(@NotNull MenuButton button);

    void remove(int slot);

    void remove(int row, int column);

    void removeRectangle(int fromSlot, int toSlot);

    void removeRectangle(int fromRow, int fromColumn, int toRow, int toColumn);

    void clear();
}

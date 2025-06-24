package com.goneworlds.core.bukkit.menu;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface Menu {
    void add(@NotNull MenuButton button);

    void add(@NotNull MenuButtonAdapter buttonAdapter);

    void set(int row, int column, @NotNull MenuButton button);

    void set(int row, int column, @NotNull MenuButtonAdapter buttonAdapter);

    void setRow(int row, @NotNull MenuButton button);

    void setRow(int row, @NotNull MenuButtonAdapter buttonAdapter);

    void setColumn(int column, @NotNull MenuButton button);

    void setColumn(int column, @NotNull MenuButtonAdapter buttonAdapter);

    void setRectangle(int fromSlot, int toSlot, @NotNull MenuButton button);

    void setRectangle(int fromSlot, int toSlot, @NotNull MenuButtonAdapter buttonAdapter);

    void setRectangle(int fromRow, int fromColumn, int toRow, int toColumn, @NotNull MenuButton button);

    void setRectangle(int fromRow, int fromColumn, int toRow, int toColumn, @NotNull MenuButtonAdapter buttonAdapter);

    void setBorders(@NotNull MenuButton button);

    void setBorders(@NotNull MenuButtonAdapter buttonAdapter);

    void set(int slot, @NotNull MenuButton button);

    void set(int slot, @NotNull MenuButtonAdapter buttonAdapter);

    void setAll(@NotNull MenuButton button);

    void setAll(@NotNull MenuButtonAdapter buttonAdapter);

    void fillRow(int row, @NotNull MenuButton button);

    void fillRow(int row, @NotNull MenuButtonAdapter buttonAdapter);

    void fillColumn(int column, @NotNull MenuButton button);

    void fillColumn(int column, @NotNull MenuButtonAdapter buttonAdapter);

    void fillRectangle(int from, int to, @NotNull MenuButton button);

    void fillRectangle(int from, int to, @NotNull MenuButtonAdapter buttonAdapter);

    void fillRectangle(int fromRow, int fromColumn, int toRow, int toColumn, @NotNull MenuButton button);

    void fillRectangle(int fromRow, int fromColumn, int toRow, int toColumn, @NotNull MenuButtonAdapter buttonAdapter);

    void fillBorders(@NotNull MenuButton button);

    void fillBorders(@NotNull MenuButtonAdapter buttonAdapter);

    void fillAll(@NotNull MenuButton button);

    void fillAll(@NotNull MenuButtonAdapter buttonAdapter);

    void remove(int slot);

    void remove(int row, int column);

    void removeRectangle(int fromSlot, int toSlot);

    void removeRectangle(int fromRow, int fromColumn, int toRow, int toColumn);

    void clear();
}

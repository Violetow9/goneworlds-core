package com.goneworlds.core.bukkit.api.menu;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/25/25
 */

public interface MenuButtons {
    void add(@NotNull MenuButton button);

    void set(int slot, @NotNull MenuButton button);

    void set(int row, int column, @NotNull MenuButton button);

    void setRow(int row, @NotNull MenuButton button);

    void setColumn(int column, @NotNull MenuButton button);

    void setAll(@NotNull MenuButton button);

    void setBorder(@NotNull MenuButton button);

    void setOutline(int from, int to, @NotNull MenuButton button);

    void setRectangle(int from, int to, @NotNull MenuButton button);

    void setRectangle(int startRow, int startColumn, int endRow, int endColumn, @NotNull MenuButton button);

    void fill(@NotNull MenuButton button);

    void fillEmpty(@NotNull MenuButton button);

    void fillRow(int row, @NotNull MenuButton button);

    void fillColumn(int column, @NotNull MenuButton button);

    void fillRectangle(int from, int to, @NotNull MenuButton button);

    void fillRectangle(int startRow, int startColumn, int endRow, int endColumn, @NotNull MenuButton button);

    void fillBorder(@NotNull MenuButton button);

    void fillOutline(int from, int to, @NotNull MenuButton button);

    void remove(int slot);

    void remove(int row, int column);

    void removeRow(int row);

    void removeColumn(int column);

    void removeAll();

    void removeBorder();

    void removeOutline(int from, int to);

    void removeRectangle(int fromSlot, int toSlot);

    void removeBorder(int startRow, int startColumn, int endRow, int endColumn);

    void removeRectangle(int startRow, int startColumn, int endRow, int endColumn);

    void clear();

    boolean contains(int slot);
}

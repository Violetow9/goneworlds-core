package com.goneworlds.core.bukkit.menu;

import com.google.common.base.Preconditions;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record DefaultMenu(
        int columns,
        int rows,
        int size,
        @NotNull MenuSlotConverter slotConverter,
        @NotNull MenuView view
) implements Menu {

    @Override
    public void add(@NotNull MenuButton button) {
        for (int slot = 0; slot < this.size; slot++) {
            if (!this.view.contains(slot)) {
                set(slot, button);
                return;
            }
        }
        throw new IllegalStateException("No available slots to add the button.");
    }

    @Override
    public void set(int row, int column, @NotNull MenuButton button) {
        set(this.slotConverter.convertToSlot(row, column), button);
    }

    @Override
    public void setRectangle(int fromSlot, int toSlot, @NotNull MenuButton button) {
        Preconditions.checkArgument(fromSlot >= 0);
        Preconditions.checkArgument(toSlot >= 0);
        Preconditions.checkArgument(fromSlot < toSlot);

        int fromRow = this.slotConverter.convertToRow(fromSlot);
        int fromColumn = this.slotConverter.convertToColumn(fromSlot);
        int toRow = this.slotConverter.convertToRow(toSlot);
        int toColumn = this.slotConverter.convertToColumn(toSlot);

        setRectangle(fromRow, fromColumn, toRow, toColumn, button);
    }

    @Override
    public void setRectangle(int fromRow, int fromColumn, int toRow, int toColumn, @NotNull MenuButton button) {
        for (int row = fromRow; row <= toRow; row++) {
            for (int column = fromColumn; column <= toColumn; column++) {
                set(row, column, button);
            }
        }
    }

    @Override
    public void fill(@NotNull MenuButton button) {
        for (int slot = 0; slot < this.size; slot++) {
            if (!this.view.contains(slot)) {
                set(slot, button);
            }
        }
    }

    @Override
    public void fillEmpty(@NotNull MenuButton button) {
        for (int slot = 0; slot < this.size; slot++) {
            if (!this.view.contains(slot)) {
                set(slot, button);
            }
        }
    }

    @Override
    public void fillRow(int row, @NotNull MenuButton button) {
        for (int slot = 0; slot < this.size; slot++) {
            int slotRow = this.slotConverter.convertToRow(slot);
            if (slotRow == row) {
                set(slot, button);
            }
        }
    }

    @Override
    public void fillColumn(int column, @NotNull MenuButton button) {
        for (int slot = 0; slot < this.size; slot++) {
            int slotColumn = this.slotConverter.convertToColumn(slot);
            if (slotColumn == column) {
                set(slot, button);
            }
        }
    }

    @Override
    public void set(int slot, @NotNull MenuButton button) {
        Preconditions.checkArgument(slot >= 0);
        Preconditions.checkNotNull(button);

        if (this.view.contains(slot)) {
            remove(slot);
        }

        this.view.set(slot, button);
    }

    @Override
    public void setRow(int row, @NotNull MenuButton button) {
        for (int slot = 0; slot < this.size; slot++) {
            int slotRow = this.slotConverter.convertToRow(slot);
            if (slotRow == row) {
                set(slot, button);
            }
        }
    }

    @Override
    public void setColumn(int column, @NotNull MenuButton button) {
        for (int slot = 0; slot < this.size; slot++) {
            int slotColumn = this.slotConverter.convertToColumn(slot);
            if (slotColumn == column) {
                set(slot, button);
            }
        }
    }

    @Override
    public void setAll(@NotNull MenuButton button) {
        for (int slot = 0; slot < this.size; slot++) {
            set(slot, button);
        }
    }

    @Override
    public void setBorder(@NotNull MenuButton button) {
        for (int row = 0; row < this.rows; row++) {
            for (int column = 0; column < this.columns; column++) {
                if (row == 0 || row == this.rows - 1 || column == 0 || column == this.columns - 1) {
                    set(row, column, button);
                }
            }
        }
    }

    @Override
    public void setOutline(int from, int to, @NotNull MenuButton button) {
        for (int row = from; row <= to; row++) {
            set(row, from, button);
            set(row, to, button);
        }
        for (int column = from; column <= to; column++) {
            set(from, column, button);
            set(to, column, button);
        }
    }

    @Override
    public void fillRectangle(int from, int to, @NotNull MenuButton button) {
        for (int slot = from; slot <= to; slot++) {
            if (!this.view.contains(slot)) {
                set(slot, button);
            }
        }
    }

    @Override
    public void fillRectangle(int fromRow, int fromColumn, int toRow, int toColumn, @NotNull MenuButton button) {
        for (int row = fromRow; row <= toRow; row++) {
            for (int column = fromColumn; column <= toColumn; column++) {
                int slot = this.slotConverter.convertToSlot(row, column);
                if (!this.view.contains(slot)) {
                    set(slot, button);
                }
            }
        }
    }

    @Override
    public void fillBorder(@NotNull MenuButton button) {
        for (int row = 0; row < this.rows; row++) {
            for (int column = 0; column < this.columns; column++) {
                if (row == 0 || row == this.rows - 1 || column == 0 || column == this.columns - 1) {
                    int slot = this.slotConverter.convertToSlot(row, column);
                    if (!this.view.contains(slot)) {
                        set(slot, button);
                    }
                }
            }
        }
    }

    @Override
    public void fillOutline(int from, int to, @NotNull MenuButton button) {
        for (int row = from; row <= to; row++) {
            int slotLeft = this.slotConverter.convertToSlot(row, from);
            int slotRight = this.slotConverter.convertToSlot(row, to);
            if (!this.view.contains(slotLeft)) {
                set(slotLeft, button);
            }
            if (!this.view.contains(slotRight)) {
                set(slotRight, button);
            }
        }
        for (int column = from; column <= to; column++) {
            int slotTop = this.slotConverter.convertToSlot(from, column);
            int slotBottom = this.slotConverter.convertToSlot(to, column);
            if (!this.view.contains(slotTop)) {
                set(slotTop, button);
            }
            if (!this.view.contains(slotBottom)) {
                set(slotBottom, button);
            }
        }
    }

    @Override
    public void remove(int slot) {
        this.view.remove(slot);
        this.view.remove(slot);
    }

    @Override
    public void removeRow(int row) {
        for (int slot = 0; slot < this.size; slot++) {
            int slotRow = this.slotConverter.convertToRow(slot);
            if (slotRow == row) {
                remove(slot);
            }
        }
    }

    @Override
    public void removeColumn(int column) {
        for (int slot = 0; slot < this.size; slot++) {
            int slotColumn = this.slotConverter.convertToColumn(slot);
            if (slotColumn == column) {
                remove(slot);
            }
        }
    }

    @Override
    public void removeAll() {
        clear();
    }

    @Override
    public void removeBorder() {
        for (int row = 0; row < this.rows; row++) {
            remove(row, 0);
            remove(row, this.columns - 1);
        }
        for (int column = 0; column < this.columns; column++) {
            remove(0, column);
            remove(this.rows - 1, column);
        }
    }

    @Override
    public void removeOutline(int from, int to) {
        for (int row = from; row <= to; row++) {
            remove(row, from);
            remove(row, to);
        }
        for (int column = from; column <= to; column++) {
            remove(from, column);
            remove(to, column);
        }
    }

    @Override
    public void removeBorder(int startRow, int startColumn, int endRow, int endColumn) {
        for (int row = startRow; row <= endRow; row++) {
            remove(row, startColumn);
            remove(row, endColumn);
        }
        for (int column = startColumn; column <= endColumn; column++) {
            remove(startRow, column);
            remove(endRow, column);
        }
    }

    @Override
    public void remove(int row, int column) {
        remove(this.slotConverter.convertToSlot(row, column));
    }

    @Override
    public void removeRectangle(int fromSlot, int toSlot) {
        Preconditions.checkArgument(fromSlot >= 0);
        Preconditions.checkArgument(toSlot >= 0);
        Preconditions.checkArgument(fromSlot < toSlot);

        for (int slot = fromSlot; slot <= toSlot; slot++) {
            remove(slot);
        }
    }

    @Override
    public void removeRectangle(int fromRow, int fromColumn, int toRow, int toColumn) {
        Preconditions.checkArgument(fromRow >= 0);
        Preconditions.checkArgument(fromColumn >= 0);
        Preconditions.checkArgument(toRow >= 0);
        Preconditions.checkArgument(toColumn >= 0);
        Preconditions.checkArgument(fromRow < toRow);
        Preconditions.checkArgument(fromColumn < toColumn);

        for (int row = fromRow; row <= toRow; row++) {
            for (int column = fromColumn; column <= toColumn; column++) {
                remove(row, column);
            }
        }
    }

    @Override
    public void clear() {
        this.view.clear();
    }

    @Override
    public boolean contains(int slot) {
        return this.view.contains(slot);
    }
}

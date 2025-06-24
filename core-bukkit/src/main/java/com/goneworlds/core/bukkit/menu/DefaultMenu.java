package com.goneworlds.core.bukkit.menu;

import com.google.common.base.Preconditions;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

@RequiredArgsConstructor
public class DefaultMenu implements Menu {
    private final Player player;
    private final int columns;
    private final int rows;
    private final MenuSlotConverter slotConverter;
    private final MenuInventory inventory;
    private final MenuContents contents;

    @Override
    public void add(@NotNull MenuButton button) {
        for (int slot = 0; slot < this.inventory.size(); slot++) {
            if (!this.contents.contains(slot)) {
                set(slot, button);
                return;
            }
        }
        throw new IllegalStateException("No available slots to add the button.");
    }

    @Override
    public void add(@NotNull MenuButtonAdapter buttonAdapter) {
        MenuButton button = MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick);
        add(button);
    }

    @Override
    public void set(int row, int column, @NotNull MenuButton button) {
        set(this.slotConverter.convertToSlot(row, column), button);
    }

    @Override
    public void set(int row, int column, @NotNull MenuButtonAdapter buttonAdapter) {
        set(row, column, MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void setRow(int row, @NotNull MenuButton button) {
        for (int column = 0; column < this.columns; column++) {
            set(row, column, button);
        }
    }

    @Override
    public void setRow(int row, @NotNull MenuButtonAdapter buttonAdapter) {
        setRow(row, MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void setColumn(int column, @NotNull MenuButton button) {
        for (int row = 0; row < this.rows; row++) {
            set(row, column, button);
        }
    }

    @Override
    public void setColumn(int column, @NotNull MenuButtonAdapter buttonAdapter) {
        setColumn(column, MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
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
    public void setRectangle(int fromSlot, int toSlot, @NotNull MenuButtonAdapter buttonAdapter) {
        setRectangle(fromSlot, toSlot, MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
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
    public void setRectangle(int fromRow, int fromColumn, int toRow, int toColumn, @NotNull MenuButtonAdapter buttonAdapter) {
        setRectangle(fromRow, fromColumn, toRow, toColumn, MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void setBorders(@NotNull MenuButton button) {
        for (int row = 0; row < this.rows; row++) {
            for (int column = 0; column < this.columns; column++) {
                if (row == 0 || row == this.rows - 1 || column == 0 || column == this.columns - 1) {
                    set(row, column, button);
                }
            }
        }
    }

    @Override
    public void setBorders(@NotNull MenuButtonAdapter buttonAdapter) {
        setBorders(MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void set(int slot, @NotNull MenuButton button) {
        Preconditions.checkArgument(slot >= 0);
        Preconditions.checkNotNull(button);

        if (this.contents.contains(slot)) {
            remove(slot);
        }

        this.inventory.set(slot, button.itemSupplier().get());
        this.contents.set(slot, button);
    }

    @Override
    public void set(int slot, @NotNull MenuButtonAdapter buttonAdapter) {
        set(slot, MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void setAll(@NotNull MenuButton button) {
        for (int slot = 0; slot < this.inventory.size(); slot++) {
            set(slot, button);
        }
    }

    @Override
    public void setAll(@NotNull MenuButtonAdapter buttonAdapter) {
        setAll(MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void fillRow(int row, @NotNull MenuButton button) {
        for (int column = 0; column < this.columns; column++) {
            int slot = this.slotConverter.convertToSlot(row, column);
            if (!this.contents.contains(slot)) {
                set(slot, button);
            }
        }
    }

    @Override
    public void fillRow(int row, @NotNull MenuButtonAdapter buttonAdapter) {
        fillRow(row, MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void fillColumn(int column, @NotNull MenuButton button) {
        for (int row = 0; row < this.rows; row++) {
            int slot = this.slotConverter.convertToSlot(row, column);
            if (!this.contents.contains(slot)) {
                set(slot, button);
            }
        }
    }

    @Override
    public void fillColumn(int column, @NotNull MenuButtonAdapter buttonAdapter) {
        fillColumn(column, MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void fillRectangle(int from, int to, @NotNull MenuButton button) {
        for (int slot = from; slot <= to; slot++) {
            if (!this.contents.contains(slot)) {
                set(slot, button);
            }
        }
    }

    @Override
    public void fillRectangle(int from, int to, @NotNull MenuButtonAdapter buttonAdapter) {
        fillRectangle(from, to, MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void fillRectangle(int fromRow, int fromColumn, int toRow, int toColumn, @NotNull MenuButton button) {
        for (int row = fromRow; row <= toRow; row++) {
            for (int column = fromColumn; column <= toColumn; column++) {
                int slot = this.slotConverter.convertToSlot(row, column);
                if (!this.contents.contains(slot)) {
                    set(slot, button);
                }
            }
        }
    }

    @Override
    public void fillRectangle(int fromRow, int fromColumn, int toRow, int toColumn, @NotNull MenuButtonAdapter buttonAdapter) {
        fillRectangle(fromRow, fromColumn, toRow, toColumn, MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void fillBorders(@NotNull MenuButton button) {
        for (int row = 0; row < this.rows; row++) {
            for (int column = 0; column < this.columns; column++) {
                if (row == 0 || row == this.rows - 1 || column == 0 || column == this.columns - 1) {
                    int slot = this.slotConverter.convertToSlot(row, column);
                    if (!this.contents.contains(slot)) {
                        set(slot, button);
                    }
                }
            }
        }
    }

    @Override
    public void fillBorders(@NotNull MenuButtonAdapter buttonAdapter) {
        fillBorders(MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void fillAll(@NotNull MenuButton button) {
        for (int slot = 0; slot < this.inventory.size(); slot++) {
            if (!this.contents.contains(slot)) {
                set(slot, button);
            }
        }
    }

    @Override
    public void fillAll(@NotNull MenuButtonAdapter buttonAdapter) {
        fillAll(MenuButton.of(buttonAdapter.getItem(this.player), buttonAdapter::onClick));
    }

    @Override
    public void remove(int slot) {
        this.contents.remove(slot);
        this.inventory.remove(slot);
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
        this.contents.clear();
        this.inventory.clear();
    }
}

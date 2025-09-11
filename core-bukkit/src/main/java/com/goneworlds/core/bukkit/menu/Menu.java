package com.goneworlds.core.bukkit.menu;

import com.goneworlds.core.bukkit.menu.fill.MenuFillStrategy;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record Menu(
        @NotNull Player player,
        int size,
        int columns,
        int rows,
        @NotNull MenuContents contents,
        @NotNull MenuInventory inventory,
        @NotNull MenuAdapter adapter
) {

    public void add(@NotNull MenuButton button) throws IllegalStateException {
        int firstEmptySlot = this.contents.firstEmptySlot()
                .orElseThrow(() -> new IllegalStateException("No available slots to add the button."));
        set(firstEmptySlot, button);
    }

    public void set(@NotNull MenuSlot slot, @NotNull MenuButton button) {
        set(slot.toSlot(this.columns), button);
    }

    public void set(int slot, @NotNull MenuButton button) {
        this.contents.set(slot, button);
        this.inventory.set(slot, button.itemProvider().getItem(this.player));
    }

    public void fill(@NotNull MenuFillStrategy fillStrategy) {
        fillStrategy.fill(this);
    }

    public void remove(int slot) {
        this.contents.remove(slot);
        this.inventory.remove(slot);
    }
}

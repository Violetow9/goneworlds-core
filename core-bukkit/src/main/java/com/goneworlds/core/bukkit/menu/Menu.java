package com.goneworlds.core.bukkit.menu;

import com.goneworlds.core.bukkit.menu.fill.MenuFillStrategy;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record Menu(
        int size,
        int columns,
        int rows,
        @NotNull MenuContents contents,
        @NotNull MenuInventory inventory,
        @NotNull MenuAdapter adapter
) {

    public void add(@NotNull MenuButton button) {
        
    }

    public void set(int slot, @NotNull MenuButton button) {
        this.contents.set(slot, button);
        this.inventory.set(slot, button.ge);
    }

    public void fill(@NotNull MenuFillStrategy fillStrategy) {
        fillStrategy.fill(this);
    }
}

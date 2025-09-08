package com.goneworlds.core.bukkit.menu;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

public class AllMenuFiller implements MenuFiller {

    @Override
    public void fill(@NotNull MenuAdapter menuAdapter, @NotNull MenuContents contents) {
        for (int slot = 0; slot < this.inventory.size(); slot++) {
            if (!this.contents.contains(slot)) {
                set(slot, button);
            }
        }
    }
}

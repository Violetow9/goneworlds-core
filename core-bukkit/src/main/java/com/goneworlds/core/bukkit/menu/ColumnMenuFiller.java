package com.goneworlds.core.bukkit.menu;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

@RequiredArgsConstructor
public class ColumnMenuFiller implements MenuFiller {
    private final int column;
    private final MenuButton button;

    @Override
    public void fill(@NotNull MenuAdapter menuAdapter, @NotNull MenuContents contents) {
        for (int row = 0; row < menuAdapter.options().rows(); row++) {
            int slot = MenuSlotConverter.convertToSlot(row, this.column, menuAdapter.options().columns());
            if (!contents.contains(slot)) {
                contents.set(slot, button);
            }
        }
    }
}

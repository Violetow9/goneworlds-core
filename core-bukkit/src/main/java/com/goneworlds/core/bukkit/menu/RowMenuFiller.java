package com.goneworlds.core.bukkit.menu;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

@RequiredArgsConstructor
public class RowMenuFiller implements MenuFiller {
    private final int row;
    private final MenuButton button;

    @Override
    public void fill(@NotNull MenuAdapter menuAdapter, @NotNull MenuContents contents) {
        for (int column = 0; column < menuAdapter.options().columns(); column++) {
            int slot = MenuSlotConverter.convertToSlot(this.row, column, menuAdapter.options().columns());
            if (!contents.contains(slot)) {
                contents.set(slot, button);
            }
        }
    }
}

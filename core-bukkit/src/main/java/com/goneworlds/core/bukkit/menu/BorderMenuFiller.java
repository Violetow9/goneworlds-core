package com.goneworlds.core.bukkit.menu;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

@RequiredArgsConstructor
public class BorderMenuFiller implements MenuFiller {
    private final MenuButton button;

    @Override
    public void fill(@NotNull MenuAdapter menuAdapter, @NotNull MenuContents contents) {
        for (int row = 0; row < menuAdapter.options().rows(); row++) {
            for (int column = 0; column < menuAdapter.options().columns(); column++) {
                if (row == 0 || row == menuAdapter.options().rows() - 1 || column == 0 || column == menuAdapter.options().columns() - 1) {
                    int slot = MenuSlotConverter.convertToSlot(row, column, menuAdapter.options().columns());
                    if (!contents.contains(slot)) {
                        contents.set(slot, button);
                    }
                }
            }
        }
    }
}

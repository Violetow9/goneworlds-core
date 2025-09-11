package com.goneworlds.core.bukkit.menu.fill;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuSlotConverter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

@RequiredArgsConstructor
public class BorderMenuFillStrategy implements MenuFillStrategy {
    private final MenuButton button;

    @Override
    public void fill(@NotNull Menu menu) {
        for (int row = 0; row < menu.rows(); row++) {
            for (int column = 0; column < menu.columns(); column++) {
                if (row == 0 || row == menu.rows() - 1 || column == 0 || column == menu.columns() - 1) {
                    int slot = MenuSlotConverter.convertToSlot(row, column, menu.columns());
                    if (!menu.contents().contains(slot)) {
                        menu.contents().set(slot, button);
                    }
                }
            }
        }
    }
}

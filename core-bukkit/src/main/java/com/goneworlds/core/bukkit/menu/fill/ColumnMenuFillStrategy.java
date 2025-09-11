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
public class ColumnMenuFillStrategy implements MenuFillStrategy {
    private final int column;
    private final MenuButton button;

    @Override
    public void fill(@NotNull Menu menu) {
        for (int row = 0; row < menu.rows(); row++) {
            int slot = MenuSlotConverter.convertToSlot(row, this.column, menu.columns());
            if (!menu.contents().contains(slot)) {
                menu.contents().set(slot, button);
            }
        }
    }
}

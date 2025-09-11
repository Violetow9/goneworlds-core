package com.goneworlds.core.bukkit.menu.set;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuSlotConverter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/9/25
 */

@RequiredArgsConstructor
public class ColumnMenuSetStrategy implements MenuSetStrategy {
    private final int column;
    private final MenuButton button;

    @Override
    public void set(@NotNull Menu menu) {
        for (int row = 0; row < menu.rows(); row++) {
            int slot = MenuSlotConverter.convertToSlot(row, this.column, menu.columns());
            menu.contents().set(slot, this.button);
        }
    }
}

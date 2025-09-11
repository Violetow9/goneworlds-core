package com.goneworlds.core.bukkit.menu.set;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuSlotConverter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

@RequiredArgsConstructor
public class RowMenuSetStrategy implements MenuSetStrategy {
    private final int row;
    private final MenuButton button;

    @Override
    public void set(@NotNull Menu menu) {
        for (int column = 0; column < menu.columns(); column++) {
            int slot = MenuSlotConverter.convertToSlot(this.row, column, menu.columns());
            menu.contents().set(slot, this.button);
        }
    }
}

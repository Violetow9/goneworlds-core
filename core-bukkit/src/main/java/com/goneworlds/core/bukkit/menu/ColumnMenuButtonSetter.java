package com.goneworlds.core.bukkit.menu;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/9/25
 */

@RequiredArgsConstructor
public class ColumnMenuButtonSetter implements MenuButtonSetter {
    private final int column;
    private final MenuButton button;

    @Override
    public void set(@NotNull MenuContents contents, @NotNull Menu menu) {
        for (int row = 0; row < menu.rows(); row++) {
            contents.set(MenuSlot.of(this.column, row), this.button);
        }
    }
}

package com.goneworlds.core.bukkit.menu;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/9/25
 */

@RequiredArgsConstructor
public class RowMenuButtonSetter implements MenuButtonSetter {
    private final int row;
    private final MenuButton button;

    @Override
    public void set(@NotNull MenuContents contents, @NotNull Menu menu) {
        for (int column = 0; column < menu.columns(); column++) {
            contents.set(MenuSlot.of(column, this.row), this.button);
        }
    }
}

package com.goneworlds.core.bukkit.menu.fill;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

@RequiredArgsConstructor
public class AllMenuFillStrategy implements MenuFillStrategy {
    private final MenuButton button;

    @Override
    public void fill(@NotNull Menu menu) {
        for (int slot = 0; slot < menu.size(); slot++) {
            if (!menu.contents().contains(slot)) {
                menu.contents().set(slot, button);
            }
        }
    }
}

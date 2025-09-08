package com.goneworlds.core.bukkit.menu;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

@RequiredArgsConstructor
public class RectangleMenuFiller implements MenuFiller {
    private final int from;
    private final int to;
    private final MenuButton button;

    @Override
    public void fill(@NotNull MenuAdapter menuAdapter, @NotNull MenuContents contents) {
        for (int slot = from; slot <= to; slot++) {
            if (!contents.contains(slot)) {
                contents.set(slot, button);
            }
        }
    }
}

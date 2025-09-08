package com.goneworlds.core.bukkit.menu;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

public interface MenuFiller {
    void fill(@NotNull MenuAdapter menuAdapter, @NotNull MenuContents contents);
}

package com.goneworlds.core.bukkit.menu.fill;

import com.goneworlds.core.bukkit.menu.Menu;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/11/25
 */

public interface MenuFillStrategy {
    void fill(@NotNull Menu menu);
}

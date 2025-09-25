package com.goneworlds.core.bukkit.api.menu;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

public interface MenuButtonClickHandler {
    void onClick(@NotNull MenuButtonClickContext context);
}

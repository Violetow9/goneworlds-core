package com.goneworlds.core.bukkit.api.menu;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

public interface MenuOpenHandler {
    void handleOpen(@NotNull Player player, @NotNull MenuButtons menuButtons);
}

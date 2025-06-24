package com.goneworlds.core.bukkit.menu;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface MenuButtonAdapter {
    @NotNull ItemStack getItem(@NotNull Player player);

    void onClick(@NotNull MenuButtonClickContext context);
}

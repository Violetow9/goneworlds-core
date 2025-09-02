package com.goneworlds.core.bukkit.hotbar.button;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface HotbarButtonAdapter {
    @NotNull ItemStack getItem(@NotNull Player player);

    void onClick(@NotNull HotbarButtonClickContext clickContext);
}

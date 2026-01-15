package com.goneworlds.core.daemon.kit;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public interface KitItemProvider {
    @NotNull ItemStack getItem();
}

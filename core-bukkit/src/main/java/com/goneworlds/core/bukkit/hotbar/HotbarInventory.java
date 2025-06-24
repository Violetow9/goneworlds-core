package com.goneworlds.core.bukkit.hotbar;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 07/04/2024
 */

public interface HotbarInventory {
    void set(int slot, @NotNull ItemStack itemStack);

    void remove(int slot);

    void clear();

    int size();
}

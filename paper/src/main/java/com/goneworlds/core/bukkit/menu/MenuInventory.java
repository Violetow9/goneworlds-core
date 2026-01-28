package com.goneworlds.core.bukkit.menu;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 4/22/24
 */

public interface MenuInventory {
    void set(int slot, @NotNull ItemStack itemStack);

    void remove(int slot);

    void clear();

    int size();
}

package com.goneworlds.core.bukkit.hotbar;

import lombok.RequiredArgsConstructor;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 07/04/2024
 */

@RequiredArgsConstructor
public class BukkitHotbarInventory implements HotbarInventory {
    private final Inventory inventory;

    @Override
    public void set(int slot, @NotNull ItemStack itemStack) {
        this.inventory.setItem(slot, itemStack);
    }

    @Override
    public void remove(int slot) {
        this.inventory.setItem(slot, null);
    }

    @Override
    public void clear() {
        this.inventory.clear();
    }

    @Override
    public int size() {
        return this.inventory.getSize();
    }
}

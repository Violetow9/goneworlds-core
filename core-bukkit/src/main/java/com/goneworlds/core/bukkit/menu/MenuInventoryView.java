package com.goneworlds.core.bukkit.menu;

import lombok.RequiredArgsConstructor;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 4/22/24
 */

@RequiredArgsConstructor
public class MenuInventoryView implements MenuInventory {
    private final InventoryView inventoryView;

    @Override
    public void set(int slot, @NotNull ItemStack itemStack) {
        this.inventoryView.setItem(slot, itemStack);
    }

    @Override
    public void remove(int slot) {
        this.inventoryView.setItem(slot, null);
    }

    @Override
    public void clear() {
        this.inventoryView.getTopInventory().clear();
        this.inventoryView.getBottomInventory().clear();
    }

    @Override
    public int size() {
        return this.inventoryView.getTopInventory().getSize() + this.inventoryView.getBottomInventory().getSize();
    }
}

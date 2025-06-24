package com.goneworlds.core.bukkit.item;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/16/24
 */

public class ItemAdapter {

    public @NotNull ItemStack toItemStack(@NotNull Item item) {
        ItemStack itemStack = new ItemStack(item.material(), item.amount());
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(item.name());
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
}

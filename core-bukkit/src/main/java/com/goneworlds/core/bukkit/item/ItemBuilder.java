package com.goneworlds.core.bukkit.item;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/16/24
 */

public interface ItemBuilder {
    @NotNull
    ItemBuilder fromItemStack(@NotNull ItemStack itemStack);

    @NotNull
    ItemBuilder type(@NotNull Material material);

    @NotNull
    ItemBuilder amount(int amount);

    @NotNull
    ItemBuilder name(@NotNull Component component);

    @NotNull
    Item build();
}

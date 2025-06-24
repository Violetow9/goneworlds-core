package com.goneworlds.core.bukkit.item;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/16/24
 */

public class BasicItemBuilder implements ItemBuilder {
    private Material material;
    private int amount;
    private Component name;

    @Override
    public @NotNull ItemBuilder fromItemStack(@NotNull ItemStack itemStack) {
        this.material = itemStack.getType();
        this.amount = itemStack.getAmount();
        return this;
    }

    @Override
    public @NotNull ItemBuilder type(@NotNull Material material) {
        this.material = material;
        return this;
    }

    @Override
    public @NotNull ItemBuilder amount(int amount) {
        this.amount = amount;
        return this;
    }

    @Override
    public @NotNull ItemBuilder name(@NotNull Component component) {
        this.name = component;
        return this;
    }

    @Override
    public @NotNull Item build() {
        return new Item(this.material, this.amount, this.name);
    }
}

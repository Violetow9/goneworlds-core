package com.goneworlds.core.agora.hero;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * Created by Violetow9 on 06/01/2025
 */

public record Hero(
        @NotNull String id,
        @NotNull String name,
        @NotNull ItemStack icon
) {

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Hero hero)) return false;
        return Objects.equals(id, hero.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

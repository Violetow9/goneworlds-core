package com.goneworlds.core.daemon.combatlogger;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

import java.util.Arrays;
import java.util.Objects;

/**
 * Created by Violetow9 on 30/01/2025
 */

public record CombatLoggerData(
        @Nullable ItemStack @NotNull [] inventory,
        @Nullable ItemStack mainHandItem,
        @Nullable ItemStack offHandItem,
        int heldItemSlot
) {

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CombatLoggerData(
                ItemStack[] inventory1, ItemStack mainHandItem1, ItemStack offHandItem1,
                int itemSlot
        ))) return false;
        return heldItemSlot == itemSlot &&
                Objects.equals(mainHandItem, mainHandItem1) &&
                Objects.equals(offHandItem, offHandItem1) &&
                Objects.deepEquals(inventory, inventory1);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(inventory), mainHandItem, offHandItem, heldItemSlot);
    }

    @Override
    public @NonNull String toString() {
        return "CombatLoggerData{" +
                "inventory=" + Arrays.toString(inventory) +
                ", mainHandItem=" + mainHandItem +
                ", offHandItem=" + offHandItem +
                ", heldItemSlot=" + heldItemSlot +
                '}';
    }
}

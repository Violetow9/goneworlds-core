package com.goneworlds.core.daemon.dropout;

import com.goneworlds.core.daemon.world.WorldPosition;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public interface DropOutStrategy {
    void dropItem(@NotNull ItemStack itemStack, @NotNull WorldPosition position);
}

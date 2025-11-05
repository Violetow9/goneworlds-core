package com.goneworlds.core.daemon.resource;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 27/01/2025
 */

public record ResourceDrop(
        @NotNull ItemStack itemStack,
        @NotNull ResourceDropRate dropRate
) {
}

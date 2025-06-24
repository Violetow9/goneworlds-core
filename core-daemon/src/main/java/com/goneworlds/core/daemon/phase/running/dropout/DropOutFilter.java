package com.goneworlds.core.daemon.phase.running.dropout;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 31/01/2025
 */

public interface DropOutFilter {
    boolean shouldDropOut(@NotNull ItemStack itemStack);
}

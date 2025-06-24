package com.goneworlds.core.daemon.phase.running.dropout;

import com.goneworlds.core.daemon.world.WorldPosition;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 31/01/2025
 */

public interface DropOut {
    @NotNull WorldPosition getPosition();

    @NotNull List<ItemStack> getContents();
}

package com.goneworlds.core.agora.hero;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 06/01/2025
 */

public record Hero(@NotNull String id, @NotNull String name, @NotNull ItemStack icon) {
}

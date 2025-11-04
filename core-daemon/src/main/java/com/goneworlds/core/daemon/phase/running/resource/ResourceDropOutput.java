package com.goneworlds.core.daemon.phase.running.resource;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * Created by Violetow9 on 27/01/2025
 */

public record ResourceDropOutput(@NotNull Map<ItemStack, Integer> drops) {
}

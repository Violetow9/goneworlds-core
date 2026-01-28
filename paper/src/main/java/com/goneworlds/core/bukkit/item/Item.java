package com.goneworlds.core.bukkit.item;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/16/24
 */

public record Item(@NotNull Material material,
                   int amount,
                   @NotNull Component name) {
}

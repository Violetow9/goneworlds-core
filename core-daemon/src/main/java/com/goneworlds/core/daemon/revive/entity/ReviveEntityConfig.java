package com.goneworlds.core.daemon.revive.entity;

import org.bukkit.Material;
import org.jetbrains.annotations.NotNull;

public record ReviveEntityConfig(
        int customModelData,
        @NotNull Material itemMaterial
) {
}

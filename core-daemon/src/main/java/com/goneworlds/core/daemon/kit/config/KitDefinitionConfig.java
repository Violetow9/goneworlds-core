package com.goneworlds.core.daemon.kit.config;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public record KitDefinitionConfig(
        @NotNull String id,
        @NotNull Map<String, KitItemConfig> items,
        @NotNull List<KitArmorConfig> armor
) {
}

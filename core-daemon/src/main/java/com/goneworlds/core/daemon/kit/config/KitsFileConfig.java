package com.goneworlds.core.daemon.kit.config;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public record KitsFileConfig(
        @NotNull KitDefinitionConfig baseKit,
        @NotNull KitDefinitionConfig reviveKit,
        @NotNull List<KitDefinitionConfig> heroKits
) {
}

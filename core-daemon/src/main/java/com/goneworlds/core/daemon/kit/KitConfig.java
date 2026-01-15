package com.goneworlds.core.daemon.kit;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public record KitConfig(
        @NotNull Kit baseKit,
        @NotNull Kit reviveKit,
        @NotNull List<Kit> heroKits
) {
}

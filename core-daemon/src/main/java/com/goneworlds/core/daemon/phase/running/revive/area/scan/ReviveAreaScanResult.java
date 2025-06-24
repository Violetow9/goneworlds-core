package com.goneworlds.core.daemon.phase.running.revive.area.scan;

import org.jetbrains.annotations.NotNull;

import java.util.Iterator;
import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 on 2/26/25
 */

public record ReviveAreaScanResult(
        @NotNull Set<UUID> entities
) implements Iterable<UUID> {
    @Override
    public @NotNull Iterator<UUID> iterator() {
        return this.entities.iterator();
    }

    public boolean contains(@NotNull UUID entityId) {
        return this.entities.contains(entityId);
    }
}

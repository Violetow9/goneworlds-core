package com.goneworlds.core.daemon.revive.area.scan;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.NotNull;

import java.util.stream.Collectors;

/**
 * Created by Violetow9 on 4/1/25
 */

@Singleton
public class ReviveAreaScanner {
    private final ReviveAreaScanEntityFilter entityFilter;

    @Inject
    public ReviveAreaScanner(ReviveAreaScanEntityFilter entityFilter) {
        this.entityFilter = entityFilter;
    }

    public @NotNull ReviveAreaScanResult scanArea(@NotNull ReviveArea area) {
        return new ReviveAreaScanResult(area.world().getNearbyEntities(
                        area.boundingBox(),
                        entity -> this.entityFilter.shouldIncludeEntity(entity.getUniqueId()))
                .stream()
                .map(Entity::getUniqueId)
                .collect(Collectors.toSet()));
    }
}

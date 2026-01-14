package com.goneworlds.core.daemon.revive.area;

import com.goneworlds.core.daemon.revive.area.scan.ReviveAreaScanResult;
import com.goneworlds.core.daemon.revive.area.scan.ReviveAreaScanner;
import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.util.BoundingBox;
import org.jetbrains.annotations.NotNull;

import java.util.stream.Collectors;

/**
 * Created by Violetow9 on 2/18/25
 */

@RequiredArgsConstructor
public class BoundingBoxReviveArea implements ReviveArea {
    private final World world;
    private final BoundingBox boundingBox;

    @Override
    public @NotNull ReviveAreaScanResult scan(@NotNull ReviveAreaScanner scanner) {
        return new ReviveAreaScanResult(this.world.getNearbyEntities(this.boundingBox)
                .stream()
                .map(Entity::getUniqueId)
                .filter(scanner::shouldScan)
                .collect(Collectors.toSet()));
    }

    @Override
    public @NotNull World getWorld() {
        return this.world;
    }

    @Override
    public @NotNull Location getCenter() {
        return this.boundingBox.getCenter().toLocation(this.world);
    }
}

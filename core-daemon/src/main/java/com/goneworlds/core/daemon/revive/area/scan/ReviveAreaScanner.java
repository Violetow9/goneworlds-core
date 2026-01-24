package com.goneworlds.core.daemon.revive.area.scan;

import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.BoundingBox;
import org.jetbrains.annotations.NotNull;

import java.util.stream.Collectors;

/**
 * Created by Violetow9 on 4/1/25
 */

@Singleton
public class ReviveAreaScanner {
    private final Plugin plugin;
    private final GameMap gameMap;
    private final ReviveAreaScanEntityFilter entityFilter;

    @Inject
    public ReviveAreaScanner(Plugin plugin, GameMap gameMap, ReviveAreaScanEntityFilter entityFilter) {
        this.plugin = plugin;
        this.gameMap = gameMap;
        this.entityFilter = entityFilter;
    }

    public @NotNull ReviveAreaScanResult scanArea(@NotNull ReviveArea area) {
        World world = this.plugin.getServer().getWorld(this.gameMap.worldName());
        if (world == null) {
            throw new IllegalStateException("World not found: " + this.gameMap.worldName());
        }

        BoundingBox boundingBox = BoundingBox.of(
                area.bounds().getBottomCorner().toVector(),
                area.bounds().getTopCorner().toVector()
        );

        return new ReviveAreaScanResult(world.getNearbyEntities(
                        boundingBox,
                        entity -> this.entityFilter.shouldIncludeEntity(entity.getUniqueId()))
                .stream()
                .map(Entity::getUniqueId)
                .collect(Collectors.toSet()));
    }
}

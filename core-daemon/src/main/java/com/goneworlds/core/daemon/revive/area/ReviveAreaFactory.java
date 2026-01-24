package com.goneworlds.core.daemon.revive.area;

import com.google.inject.Singleton;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.BoundingBox;
import org.jetbrains.annotations.NotNull;

@Singleton
public class ReviveAreaFactory {

    public @NotNull ReviveArea createReviveArea(@NotNull World world, @NotNull ReviveAreaConfig.AreaConfig config) {
        BoundingBox boundingBox = BoundingBox.of(
                config.lowerBound().toLocation(world),
                config.upperBound().toLocation(world)
        );
        Location entitySpawnLocation = config.entitySpawnPoint().toLocation(world);
        entitySpawnLocation.setYaw(config.entityYaw());
        return new ReviveArea(world, boundingBox, entitySpawnLocation);
    }
}

package com.goneworlds.core.daemon.map.game.safety;

import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.world.WorldPosition;
import lombok.RequiredArgsConstructor;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/7/25
 */

@RequiredArgsConstructor
public class AirSpawnSafetyChecker implements SpawnSafetyChecker {
    private static final int FREE_HEIGHT = 3;
    private static final int AREA_SIZE = 4;
    private static final int GROUND_OFFSET = -1;

    private final Plugin plugin;
    private final GameMap gameMap;

    @Override
    public boolean isSafe(@NotNull WorldPosition position) {
        World world = this.plugin.getServer().getWorld(this.gameMap.worldName());
        if (world == null) {
            throw new IllegalStateException("World not found: " + this.gameMap.worldName());
        }

        int x = position.x();
        int y = position.y();
        int z = position.z();

        for (int dy = 0; dy < FREE_HEIGHT; dy++) {
            Block block = world.getBlockAt(x, y + dy, z);
            if (!block.getType().isAir()) {
                return false;
            }
        }

        int groundY = y + GROUND_OFFSET;
        for (int dx = 0; dx < AREA_SIZE; dx++) {
            for (int dz = 0; dz < AREA_SIZE; dz++) {
                Block groundBlock = world.getBlockAt(x + dx, groundY, z + dz);
                if (groundBlock.getType().isAir()) {
                    return false;
                }
            }
        }

        return true;
    }
}

package com.goneworlds.core.daemon.phase.running.world.spawn;

import com.goneworlds.core.daemon.phase.running.world.GameWorld;
import com.goneworlds.core.daemon.phase.running.world.GameWorldBlock;
import com.goneworlds.core.daemon.world.WorldPosition;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/7/25
 */

@RequiredArgsConstructor
public class AirSpawnSafetyChecker implements SpawnSafetyChecker {
    private static final int FREE_HEIGHT = 3;
    private static final int AREA_SIZE = 4;
    private static final int GROUND_OFFSET = -1;

    private final GameWorld world;

    @Override
    public boolean isSafe(@NotNull WorldPosition position) {
        int x = position.x();
        int y = position.y();
        int z = position.z();

        for (int dy = 0; dy < FREE_HEIGHT; dy++) {
            GameWorldBlock block = world.getBlockAt(x, y + dy, z);
            if (!block.isAir()) {
                return false;
            }
        }

        int groundY = y + GROUND_OFFSET;
        for (int dx = 0; dx < AREA_SIZE; dx++) {
            for (int dz = 0; dz < AREA_SIZE; dz++) {
                GameWorldBlock groundBlock = world.getBlockAt(x + dx, groundY, z + dz);
                if (groundBlock.isAir()) {
                    return false;
                }
            }
        }

        return true;
    }
}

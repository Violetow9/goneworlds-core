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
public class SolidSpawnSafetyChecker implements SpawnSafetyChecker {
    private final GameWorld world;

    @Override
    public boolean isSafe(@NotNull WorldPosition position) {
        GameWorldBlock under = this.world.getBlockAt(position.x(), position.y() - 1, position.z());
        return under.isSolid();
    }
}

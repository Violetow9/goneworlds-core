package com.goneworlds.core.daemon.phase.running.world.spawn;

import com.goneworlds.core.daemon.world.WorldPosition;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/7/25
 */

public class PositiveVerticalSpawnSafetyChecker implements SpawnSafetyChecker {
    @Override
    public boolean isSafe(@NotNull WorldPosition position) {
        return position.y() > 0;
    }
}

package com.goneworlds.core.daemon.phase.running.world.spawn;

import com.goneworlds.core.daemon.world.WorldPosition;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 3/7/25
 */

@RequiredArgsConstructor
public class CompositeSpawnSafetyChecker implements SpawnSafetyChecker {
    private final List<SpawnSafetyChecker> safetyCheckers;

    @Override
    public boolean isSafe(@NotNull WorldPosition position) {
        for (SpawnSafetyChecker safetyChecker : this.safetyCheckers) {
            if (!safetyChecker.isSafe(position)) {
                return false;
            }
        }
        return true;
    }
}

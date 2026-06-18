package com.goneworlds.core.daemon.map.game.randomizer;

import com.goneworlds.core.daemon.map.game.safety.SpawnSafetyChecker;
import com.goneworlds.core.daemon.world.WorldPosition;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/7/25
 */

@RequiredArgsConstructor
public class RetrySpawnRandomizer implements SpawnRandomizer {
    private final SpawnRandomizer delegate;
    private final int retryCount;
    private final SpawnSafetyChecker spawnSafetyChecker;

    @Override
    public @NotNull WorldPosition randomize(@NotNull WorldPosition position) {
        for (int attempt = 0; attempt < this.retryCount; attempt++) {
            position = this.delegate.randomize(position);
            if (this.spawnSafetyChecker.isSafe(position)) {
                return position;
            }
        }
        return position;
    }
}

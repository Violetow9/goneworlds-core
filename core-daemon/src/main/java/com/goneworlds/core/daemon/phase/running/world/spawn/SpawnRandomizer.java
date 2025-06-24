package com.goneworlds.core.daemon.phase.running.world.spawn;

import com.goneworlds.core.daemon.world.WorldPosition;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/7/25
 */

public interface SpawnRandomizer {
    @NotNull WorldPosition randomize(@NotNull WorldPosition position);
}

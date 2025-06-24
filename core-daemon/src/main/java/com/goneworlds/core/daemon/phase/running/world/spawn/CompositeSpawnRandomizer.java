package com.goneworlds.core.daemon.phase.running.world.spawn;

import com.goneworlds.core.daemon.world.WorldPosition;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 3/7/25
 */

@RequiredArgsConstructor
public class CompositeSpawnRandomizer implements SpawnRandomizer {
    private final List<SpawnRandomizer> randomizers;

    @Override
    public @NotNull WorldPosition randomize(@NotNull WorldPosition position) {
        for (SpawnRandomizer randomizer : this.randomizers) {
            position = randomizer.randomize(position);
        }
        return position;
    }
}

package com.goneworlds.core.daemon.phase.running.world.spawn;

import com.goneworlds.core.daemon.phase.running.world.GameWorld;
import com.goneworlds.core.daemon.world.WorldPosition;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Random;

/**
 * Created by Violetow9 on 3/7/25
 */

@RequiredArgsConstructor
public class ShiftSpawnRandomizer implements SpawnRandomizer {
    private final GameWorld world;
    private final Random random;
    private final int shiftFactor;
    private final int edgeFactor;

    @Override
    public @NotNull WorldPosition randomize(@NotNull WorldPosition position) {
        int shiftX = this.random.nextInt(this.shiftFactor * 2 + 1) - this.shiftFactor;
        int shiftZ = this.random.nextInt(this.shiftFactor * 2 + 1) - this.shiftFactor;

        int rawX = position.x() + shiftX;
        int rawZ = position.z() + shiftZ;

        int x = Math.clamp(
                rawX,
                this.world.getBottomCorner().x() + this.edgeFactor,
                this.world.getTopCorner().x() - this.edgeFactor
        );
        int z = Math.clamp(
                rawZ,
                this.world.getBottomCorner().z() + this.edgeFactor,
                this.world.getTopCorner().z() - this.edgeFactor
        );

        return new WorldPosition(x, position.y(), z);
    }
}

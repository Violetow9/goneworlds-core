package com.goneworlds.core.daemon.map.game.randomizer;

import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.world.WorldPosition;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Random;

/**
 * Created by Violetow9 on 3/7/25
 */

@RequiredArgsConstructor
public class ShiftSpawnRandomizer implements SpawnRandomizer {
    private final GameMap world;
    private final Random random;
    private final int shiftFactor;
    private final int edgeFactor;

    @Override
    public @NotNull WorldPosition randomize(@NotNull WorldPosition position) {
        int shiftX = this.random.nextInt(this.shiftFactor * 2 + 1) - this.shiftFactor;
        int shiftZ = this.random.nextInt(this.shiftFactor * 2 + 1) - this.shiftFactor;

        int rawX = position.x() + shiftX;
        int rawZ = position.z() + shiftZ;

        int x = (int) Math.clamp(
                rawX,
                this.world.bounds().minX() + this.edgeFactor,
                this.world.bounds().maxX() - this.edgeFactor
        );
        int z = (int) Math.clamp(
                rawZ,
                this.world.bounds().minZ() + this.edgeFactor,
                this.world.bounds().maxZ() - this.edgeFactor
        );

        return new WorldPosition(x, position.y(), z);
    }
}

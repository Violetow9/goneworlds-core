package com.goneworlds.core.daemon.map.game.randomizer;

import com.goneworlds.core.daemon.map.game.safety.SpawnSafetyChecker;
import com.goneworlds.core.daemon.world.WorldPosition;
import com.goneworlds.core.daemon.world.WorldService;
import com.goneworlds.core.daemon.world.WorldType;
import lombok.RequiredArgsConstructor;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/7/25
 */

@RequiredArgsConstructor
public class SafeVerticalSpawnRandomizer implements SpawnRandomizer {
    private final WorldService worldService;
    private final SpawnSafetyChecker spawnSafetyChecker;

    @Override
    public @NotNull WorldPosition randomize(@NotNull WorldPosition position) {
        World world = this.worldService.getWorld(WorldType.GAME);
        int topY = world.getHighestBlockYAt(position.x(), position.z());
        return new WorldPosition(position.x(), topY, position.z());

        /*for (int y = topY; y >= 1; y--) {
            if (this.spawnSafetyChecker.isSafe(position)) {
                return new WorldPosition(position.x(), y, position.z());
            }
        }
        return position;

         */
    }
}

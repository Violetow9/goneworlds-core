package com.goneworlds.core.daemon.map.game.safety;

import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.world.WorldPosition;
import lombok.RequiredArgsConstructor;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/7/25
 */

@RequiredArgsConstructor
public class SolidSpawnSafetyChecker implements SpawnSafetyChecker {
    private final Plugin plugin;
    private final GameMap gameMap;

    @Override
    public boolean isSafe(@NotNull WorldPosition position) {
        World world = this.plugin.getServer().getWorld(this.gameMap.worldName());
        if (world == null) {
            throw new IllegalStateException("World not found: " + this.gameMap.worldName());
        }
        Block under = world.getBlockAt(position.x(), position.y() - 1, position.z());
        return under.isSolid();
    }
}

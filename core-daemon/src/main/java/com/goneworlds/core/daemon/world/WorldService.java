package com.goneworlds.core.daemon.world;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;

public class WorldService {

    public @NotNull World getWorld(@NotNull WorldType type) {
        World world = Bukkit.getWorld(type.getWorldName());
        if (world == null) {
            throw new IllegalStateException("World not loaded: " + type);
        }
        return world;
    }

    public @NotNull World getLobbyWorld() {
        return getWorld(WorldType.LOBBY);
    }

    public @NotNull World getGameWorld() {
        return getWorld(WorldType.GAME);
    }

}

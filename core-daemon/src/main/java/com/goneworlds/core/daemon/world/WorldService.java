package com.goneworlds.core.daemon.world;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

@Singleton
public class WorldService {
    private final Plugin plugin;

    @Inject
    public WorldService(Plugin plugin) {
        this.plugin = plugin;
    }

    public @NotNull World getWorld(@NotNull WorldType type) {
        World world = this.plugin.getServer().getWorld(type.getWorldName());
        if (world == null) {
            throw new IllegalStateException("World not loaded: " + type);
        }
        return world;
    }
}

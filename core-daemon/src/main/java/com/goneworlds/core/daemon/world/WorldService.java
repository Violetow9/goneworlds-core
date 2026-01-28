package com.goneworlds.core.daemon.world;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

@Singleton
public class WorldService {
    private final Plugin plugin;

    @Inject
    public WorldService(Plugin plugin) {
        this.plugin = plugin;
    }

    public @NotNull World loadOrCreateWorld(@NotNull WorldType type, @NotNull WorldConfigurator configurator) {
        World world = this.plugin.getServer().getWorld(type.getWorldName());
        if (world == null) {
            WorldCreator worldCreator = new WorldCreator(type.getWorldName())
                    .environment(World.Environment.CUSTOM)
                    .generateStructures(false)
                    .type(org.bukkit.WorldType.FLAT);
            world = this.plugin.getServer().createWorld(worldCreator);
            configurator.configureWorld(Objects.requireNonNull(world));
        }
        return world;
    }

    public @NotNull World getWorld(@NotNull WorldType type) {
        World world = this.plugin.getServer().getWorld(type.getWorldName());
        if (world == null) {
            throw new IllegalStateException("World not loaded: " + type);
        }
        return world;
    }
}

package com.goneworlds.core.daemon.phase.running.world;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.running.world.spawn.*;
import com.goneworlds.core.daemon.phase.running.world.spawn.*;
import com.goneworlds.core.daemon.world.WorldCuboid;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.bukkit.Difficulty;
import org.bukkit.GameRule;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.entity.SpawnCategory;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;
import java.util.Random;

/**
 * Created by Violetow9 on 02/12/2024
 */

public class GameWorldModule extends AbstractModule {

    @Provides
    @Singleton
    public GameWorldConfig provideGameMapConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws FileNotFoundException {
        File file = new File(plugin.getDataFolder(), "game_map.json");
        FileReader fileReader = new FileReader(file);
        return gsonSerializationService.fromReader(fileReader, GameWorldConfig.class);
    }

    @Provides
    @Singleton
    @GameWorldBinding
    public World world(
            Plugin plugin,
            GameWorldConfig gameWorldConfig
    ) {
        WorldCreator worldCreator = new WorldCreator(gameWorldConfig.worldName());
        World world;
        try {
            world = plugin.getServer().createWorld(worldCreator);
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
        if (world == null) {
            throw new IllegalStateException("Could not create world " + gameWorldConfig.worldName());
        }
        world.getWorldBorder().setSize((double) 3000 * 3000);
        world.setDifficulty(Difficulty.NORMAL);
        world.setClearWeatherDuration(1000000);
        world.setGameRule(GameRule.NATURAL_REGENERATION, false);
        world.setGameRule(GameRule.DO_DAYLIGHT_CYCLE, false);
        world.setGameRule(GameRule.DO_WEATHER_CYCLE, false);
        world.setGameRule(GameRule.DO_MOB_SPAWNING, false);
        world.setGameRule(GameRule.DO_MOB_LOOT, false);
        world.setGameRule(GameRule.DO_TILE_DROPS, false);
        world.setGameRule(GameRule.DO_FIRE_TICK, false);
        world.setGameRule(GameRule.DO_LIMITED_CRAFTING, false);
        world.setGameRule(GameRule.DO_IMMEDIATE_RESPAWN, true);
        world.setGameRule(GameRule.KEEP_INVENTORY, false);
        world.setGameRule(GameRule.MOB_GRIEFING, false);
        world.setGameRule(GameRule.RANDOM_TICK_SPEED, 0);
        world.setGameRule(GameRule.REDUCED_DEBUG_INFO, true);
        world.setGameRule(GameRule.SPECTATORS_GENERATE_CHUNKS, false);
        world.setGameRule(GameRule.SPAWN_RADIUS, 0);
        world.setGameRule(GameRule.DISABLE_RAIDS, true);
        world.setGameRule(GameRule.DO_PATROL_SPAWNING, false);
        world.setGameRule(GameRule.DO_TRADER_SPAWNING, false);
        world.setGameRule(GameRule.DO_INSOMNIA, false);
        world.setGameRule(GameRule.ANNOUNCE_ADVANCEMENTS, false);
        world.setGameRule(GameRule.SPAWN_CHUNK_RADIUS, 8);
        world.setPVP(false);
        world.setStorm(false);
        world.setThundering(false);
        world.setTicksPerSpawns(SpawnCategory.ANIMAL, 0);
        world.setTicksPerSpawns(SpawnCategory.MONSTER, 0);
        world.setTicksPerSpawns(SpawnCategory.WATER_AMBIENT, 0);
        world.setTicksPerSpawns(SpawnCategory.AMBIENT, 0);
        world.setSimulationDistance(16);
        world.setViewDistance(8);
        world.setFullTime(0);
        world.getWorldBorder().setCenter(gameWorldConfig.center().toLocation(world));
        return world;
    }

    @Provides
    @Singleton
    @GameWorldBinding
    public WorldCuboid provideGameMapArea(GameWorldConfig gameWorldConfig) {
        return new WorldCuboid(
                gameWorldConfig.worldName(),
                gameWorldConfig.upperSW(),
                gameWorldConfig.lowerNE()
        );
    }

    @Provides
    @Singleton
    public GameWorld provideGameWorld(
            @GameWorldBinding World world,
            @GameWorldBinding WorldCuboid worldCuboid
    ) {
        return new BukkitGameWorld(world, worldCuboid.getUpperSW(), worldCuboid.getLowerNE());
    }

    @Provides
    @Singleton
    public SpawnSafetyChecker provideSpawnSafetyChecker(
            GameWorld gameWorld
    ) {
        return new CompositeSpawnSafetyChecker(List.of(
                new AirSpawnSafetyChecker(gameWorld),
                new PositiveVerticalSpawnSafetyChecker(),
                new SolidSpawnSafetyChecker(gameWorld)
        ));
    }

    @Provides
    @Singleton
    public SpawnRandomizer provideSpawnRandomizer(
            @GameWorldBinding World world,
            GameWorld gameWorld,
            SpawnSafetyChecker spawnSafetyChecker
    ) {
        return new RetrySpawnRandomizer(
                new CompositeSpawnRandomizer(List.of(
                        new SafeVerticalSpawnRandomizer(world, spawnSafetyChecker),
                        new ShiftSpawnRandomizer(gameWorld, new Random(), 20, 10))
                ),
                20,
                spawnSafetyChecker
        );
    }

}

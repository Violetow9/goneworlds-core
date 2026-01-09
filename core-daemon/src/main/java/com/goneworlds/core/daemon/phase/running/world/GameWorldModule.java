package com.goneworlds.core.daemon.phase.running.world;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.running.world.spawn.*;
import com.goneworlds.core.daemon.world.WorldCuboid;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.bukkit.Difficulty;
import org.bukkit.GameRules;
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
        world.setGameRule(GameRules.NATURAL_HEALTH_REGENERATION, false);
        world.setGameRule(GameRules.ADVANCE_TIME, false);
        world.setGameRule(GameRules.ADVANCE_WEATHER, false);
        world.setGameRule(GameRules.SPAWN_MOBS, false);
        world.setGameRule(GameRules.MOB_DROPS, false);
        world.setGameRule(GameRules.BLOCK_DROPS, false);
        world.setGameRule(GameRules.LIMITED_CRAFTING, false);
        world.setGameRule(GameRules.IMMEDIATE_RESPAWN, true);
        world.setGameRule(GameRules.KEEP_INVENTORY, false);
        world.setGameRule(GameRules.MOB_GRIEFING, false);
        world.setGameRule(GameRules.RANDOM_TICK_SPEED, 0);
        world.setGameRule(GameRules.REDUCED_DEBUG_INFO, true);
        world.setGameRule(GameRules.SPECTATORS_GENERATE_CHUNKS, false);
        world.setGameRule(GameRules.RESPAWN_RADIUS, 0);
        world.setGameRule(GameRules.RAIDS, false);
        world.setGameRule(GameRules.SPAWN_PATROLS, false);
        world.setGameRule(GameRules.SPAWN_WANDERING_TRADERS, false);
        world.setGameRule(GameRules.SPAWN_PHANTOMS, false);
        world.setGameRule(GameRules.SHOW_ADVANCEMENT_MESSAGES, false);
        world.setGameRule(GameRules.PVP, false);
        world.setGameRule(GameRules.ALLOW_ENTERING_NETHER_USING_PORTALS, false);
        world.setGameRule(GameRules.BLOCK_EXPLOSION_DROP_DECAY, false);
        world.setGameRule(GameRules.LAVA_SOURCE_CONVERSION, false);
        world.setGameRule(GameRules.WATER_SOURCE_CONVERSION, false);
        world.setGameRule(GameRules.SPREAD_VINES, false);
        world.setGameRule(GameRules.TNT_EXPLODES, false);
        world.setGameRule(GameRules.TNT_EXPLOSION_DROP_DECAY, false);
        world.setGameRule(GameRules.ELYTRA_MOVEMENT_CHECK, false);
        world.setGameRule(GameRules.ENDER_PEARLS_VANISH_ON_DEATH, true);
        world.setGameRule(GameRules.FORGIVE_DEAD_PLAYERS, true);
        world.setGameRule(GameRules.LOCATOR_BAR, false);
        world.setGameRule(GameRules.UNIVERSAL_ANGER, true);
        world.setGameRule(GameRules.COMMAND_BLOCK_OUTPUT, false);
        world.setGameRule(GameRules.COMMAND_BLOCKS_WORK, false);
        world.setGameRule(GameRules.SHOW_DEATH_MESSAGES, false);
        world.setGameRule(GameRules.SPAWNER_BLOCKS_WORK, false);
        world.setGameRule(GameRules.MAX_BLOCK_MODIFICATIONS, 0);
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

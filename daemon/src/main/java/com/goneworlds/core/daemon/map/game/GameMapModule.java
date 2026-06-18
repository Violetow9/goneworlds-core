package com.goneworlds.core.daemon.map.game;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.map.game.randomizer.*;
import com.goneworlds.core.daemon.map.game.safety.*;
import com.goneworlds.core.daemon.world.WorldService;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Random;

/**
 * Created by Violetow9 on 02/12/2024
 */

public class GameMapModule extends AbstractModule {

    @Provides
    @Singleton
    public GameMap provideGameMap(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws IOException {
        try (FileReader reader = new FileReader(new File(plugin.getDataFolder(), "game_map.json"))) {
            return gsonSerializationService.fromReader(reader, GameMap.class);
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("game_map.json not found in plugin data folder.");
        }
    }

    @Provides
    @Singleton
    public SpawnSafetyChecker provideSpawnSafetyChecker(Plugin plugin, GameMap gameMap) {
        return new CompositeSpawnSafetyChecker(List.of(
                new AirSpawnSafetyChecker(plugin, gameMap),
                new PositiveVerticalSpawnSafetyChecker(),
                new SolidSpawnSafetyChecker(plugin, gameMap)
        ));
    }

    @Provides
    @Singleton
    public SpawnRandomizer provideSpawnRandomizer(
            WorldService worldService,
            GameMap gameMap,
            SpawnSafetyChecker spawnSafetyChecker
    ) {
        return new RetrySpawnRandomizer(
                new CompositeSpawnRandomizer(List.of(
                        new SafeVerticalSpawnRandomizer(worldService, spawnSafetyChecker),
                        new ShiftSpawnRandomizer(gameMap, new Random(), 20, 10))
                ),
                20,
                spawnSafetyChecker
        );
    }

}

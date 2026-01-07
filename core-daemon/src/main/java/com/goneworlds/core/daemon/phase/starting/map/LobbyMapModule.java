package com.goneworlds.core.daemon.phase.starting.map;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.starting.StartingBinding;
import com.goneworlds.core.daemon.world.WorldCuboid;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Color;
import org.bukkit.Difficulty;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.entity.Display;
import org.bukkit.entity.SpawnCategory;
import org.bukkit.entity.TextDisplay;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

/**
 * Created by Violetow9 on 02/12/2024
 */

public class LobbyMapModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class, StartingBinding.class)
                .addBinding()
                .to(LobbyMapEventListener.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public LobbyMapConfig provideLobbyMapConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws FileNotFoundException {
        File file = new File(plugin.getDataFolder(), "lobby_map.json");
        FileReader fileReader = new FileReader(file);
        return gsonSerializationService.fromReader(fileReader, LobbyMapConfig.class);
    }

    @Provides
    @Singleton
    @LobbyMapBinding
    public World lobbyWorld(
            Plugin plugin,
            LobbyMapConfig lobbyMapConfig
    ) {
        WorldCreator startingWorldCreator = new WorldCreator(lobbyMapConfig.worldName());
        World world;
        try {
            world = plugin.getServer().createWorld(startingWorldCreator);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        if (world == null) {
            throw new IllegalStateException("Could not create world " + lobbyMapConfig.worldName());
        }
        world.setDifficulty(Difficulty.PEACEFUL);
        world.setClearWeatherDuration(1000000);
        /*
        world.setGameRule(GameRule.NATURAL_REGENERATION, false);
        world.setGameRule(GameRule.DO_DAYLIGHT_CYCLE, false);
        world.setGameRule(GameRule.DO_WEATHER_CYCLE, false);
        world.setGameRule(GameRule.DO_MOB_SPAWNING, false);
        world.setGameRule(GameRule.DO_MOB_LOOT, false);
        world.setGameRule(GameRule.DO_TILE_DROPS, false);
        world.setGameRule(GameRule.DO_ENTITY_DROPS, false);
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
        world.setGameRule(GameRule.PVP, false);

         */
        world.setStorm(false);
        world.setThundering(false);
        world.setTicksPerSpawns(SpawnCategory.ANIMAL, 0);
        world.setTicksPerSpawns(SpawnCategory.MONSTER, 0);
        world.setTicksPerSpawns(SpawnCategory.WATER_AMBIENT, 0);
        world.setTicksPerSpawns(SpawnCategory.AMBIENT, 0);
        world.setSimulationDistance(2);
        world.setViewDistance(2);
        world.setFullTime(0);
        world.getWorldBorder().setSize(lobbyMapConfig.size());
        world.spawn(lobbyMapConfig.spawnPoint().toLocation(world), TextDisplay.class, entity -> {
            entity.text(Component.text("Jump here!", NamedTextColor.YELLOW));
            entity.setBillboard(Display.Billboard.VERTICAL);
            entity.setBackgroundColor(Color.RED);
        });

        return world;
    }

    @Provides
    @Singleton
    public LobbyMap lobbyMap(
            @LobbyMapBinding World world,
            LobbyMapConfig lobbyMapConfig
    ) {
        return new LobbyMap(
                world,
                lobbyMapConfig.verticalSpawnDetection(),
                lobbyMapConfig.spawnPoint().toLocation(world),
                lobbyMapConfig.spawnPoints().stream()
                        .map(mapSpawnPoint -> mapSpawnPoint.toLocation(world))
                        .toList(),
                new WorldCuboid(
                        lobbyMapConfig.worldName(),
                        lobbyMapConfig.topSpawnLowerNE(),
                        lobbyMapConfig.topSpawnUpperSW()
                ),
                new WorldCuboid(
                        lobbyMapConfig.worldName(),
                        lobbyMapConfig.bottomSpawnLowerNE(),
                        lobbyMapConfig.bottomSpawnUpperSW()
                )
        );
    }
}

package com.goneworlds.core.daemon.map.lobby;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.starting.StartingBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.*;
import org.bukkit.entity.Display;
import org.bukkit.entity.SpawnCategory;
import org.bukkit.entity.TextDisplay;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 * Created by Violetow9 on 02/12/2024
 */

public class LobbyMapModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class, StartingBinding.class)
                .addBinding()
                .to(LobbyMapEventListener.class);
    }

    @Provides
    @Singleton
    public LobbyMap provideLobbyMap(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws IOException {
        try (FileReader reader = new FileReader(new File(plugin.getDataFolder(), "lobby_map.json"))) {
            return gsonSerializationService.fromReader(reader, LobbyMap.class);
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("lobby_map.json not found in plugin data folder.");
        }
    }

    @Provides
    @Singleton
    @LobbyMapBinding
    public World lobbyWorld(Plugin plugin, LobbyMap lobbyMap) {
        WorldCreator startingWorldCreator = new WorldCreator(lobbyMap.worldName());
        World world = plugin.getServer().createWorld(startingWorldCreator);
        if (world == null) {
            throw new IllegalStateException("Could not create world " + lobbyMap.worldName());
        }
        world.setDifficulty(Difficulty.PEACEFUL);
        world.setClearWeatherDuration(1000000);
//        world.setGameRule(GameRules.NATURAL_HEALTH_REGENERATION, false);
//        world.setGameRule(GameRules.ADVANCE_TIME, false);
//        world.setGameRule(GameRules.ADVANCE_WEATHER, false);
//        world.setGameRule(GameRules.SPAWN_MOBS, false);
//        world.setGameRule(GameRules.MOB_DROPS, false);
//        world.setGameRule(GameRules.BLOCK_DROPS, false);
//        world.setGameRule(GameRules.ENTITY_DROPS, false);
//        world.setGameRule(GameRules.LIMITED_CRAFTING, false);
//        world.setGameRule(GameRules.IMMEDIATE_RESPAWN, true);
//        world.setGameRule(GameRules.KEEP_INVENTORY, false);
//        world.setGameRule(GameRules.MOB_GRIEFING, false);
//        world.setGameRule(GameRules.RANDOM_TICK_SPEED, 0);
//        world.setGameRule(GameRules.REDUCED_DEBUG_INFO, true);
//        world.setGameRule(GameRules.SPECTATORS_GENERATE_CHUNKS, false);
//        world.setGameRule(GameRules.RESPAWN_RADIUS, 0);
//        world.setGameRule(GameRules.RAIDS, false);
//        world.setGameRule(GameRules.SPAWN_PATROLS, false);
//        world.setGameRule(GameRules.SPAWN_WANDERING_TRADERS, false);
//        world.setGameRule(GameRules.SPAWN_PHANTOMS, false);
//        world.setGameRule(GameRules.SHOW_ADVANCEMENT_MESSAGES, false);
//        world.setGameRule(GameRules.PVP, false);
//        world.setGameRule(GameRules.ALLOW_ENTERING_NETHER_USING_PORTALS, false);
//        world.setGameRule(GameRules.BLOCK_EXPLOSION_DROP_DECAY, false);
//        world.setGameRule(GameRules.LAVA_SOURCE_CONVERSION, false);
//        world.setGameRule(GameRules.WATER_SOURCE_CONVERSION, false);
//        world.setGameRule(GameRules.SPREAD_VINES, false);
//        world.setGameRule(GameRules.TNT_EXPLODES, false);
//        world.setGameRule(GameRules.TNT_EXPLOSION_DROP_DECAY, false);
//        world.setGameRule(GameRules.ELYTRA_MOVEMENT_CHECK, false);
//        world.setGameRule(GameRules.ENDER_PEARLS_VANISH_ON_DEATH, true);
//        world.setGameRule(GameRules.FORGIVE_DEAD_PLAYERS, true);
//        world.setGameRule(GameRules.LOCATOR_BAR, false);
//        world.setGameRule(GameRules.UNIVERSAL_ANGER, true);
//        world.setGameRule(GameRules.COMMAND_BLOCK_OUTPUT, false);
//        world.setGameRule(GameRules.COMMAND_BLOCKS_WORK, false);
//        world.setGameRule(GameRules.SHOW_DEATH_MESSAGES, false);
//        world.setGameRule(GameRules.SPAWNER_BLOCKS_WORK, false);

        world.setGameRule(GameRule.NATURAL_REGENERATION, false);
        world.setGameRule(GameRule.DO_DAYLIGHT_CYCLE, false);
        world.setGameRule(GameRule.DO_WEATHER_CYCLE, false);
        world.setGameRule(GameRule.DO_MOB_SPAWNING, false);
        world.setGameRule(GameRule.DO_MOB_LOOT, false);
        world.setGameRule(GameRule.DO_TILE_DROPS, false);
        world.setGameRule(GameRule.DO_ENTITY_DROPS, false);
        world.setGameRule(GameRule.DO_LIMITED_CRAFTING, false);
        world.setGameRule(GameRule.DO_IMMEDIATE_RESPAWN, true);
        world.setGameRule(GameRule.KEEP_INVENTORY, false);
        world.setGameRule(GameRule.MOB_GRIEFING, false);
        world.setGameRule(GameRule.RANDOM_TICK_SPEED, 0);
        world.setGameRule(GameRule.REDUCED_DEBUG_INFO, true);
        world.setGameRule(GameRule.SPECTATORS_GENERATE_CHUNKS, false);
        world.setGameRule(GameRule.SPAWN_RADIUS, 0);
        world.setGameRule(GameRule.DO_PATROL_SPAWNING, false);
        world.setGameRule(GameRule.DO_TRADER_SPAWNING, false);
        world.setGameRule(GameRule.DO_INSOMNIA, false);  // Controls phantom spawning
        world.setGameRule(GameRule.ANNOUNCE_ADVANCEMENTS, false);
        world.setGameRule(GameRule.BLOCK_EXPLOSION_DROP_DECAY, false);
        world.setGameRule(GameRule.LAVA_SOURCE_CONVERSION, false);
        world.setGameRule(GameRule.WATER_SOURCE_CONVERSION, false);
        world.setGameRule(GameRule.TNT_EXPLOSION_DROP_DECAY, false);
        world.setGameRule(GameRule.ENDER_PEARLS_VANISH_ON_DEATH, true);
        world.setGameRule(GameRule.FORGIVE_DEAD_PLAYERS, true);
        world.setGameRule(GameRule.UNIVERSAL_ANGER, true);
        world.setGameRule(GameRule.COMMAND_BLOCK_OUTPUT, false);
        world.setGameRule(GameRule.SHOW_DEATH_MESSAGES, false);
        world.setGameRule(GameRule.DISABLE_RAIDS, true);
        world.setGameRule(GameRule.DISABLE_ELYTRA_MOVEMENT_CHECK, true);
        world.setPVP(false);
        world.setStorm(false);
        world.setThundering(false);
        world.setTicksPerSpawns(SpawnCategory.ANIMAL, 0);
        world.setTicksPerSpawns(SpawnCategory.MONSTER, 0);
        world.setTicksPerSpawns(SpawnCategory.WATER_AMBIENT, 0);
        world.setTicksPerSpawns(SpawnCategory.AMBIENT, 0);
        world.setSimulationDistance(2);
        world.setViewDistance(2);
        world.setFullTime(0);
        world.spawn(lobbyMap.spawnPoint().toLocation(world), TextDisplay.class, entity -> {
            entity.text(Component.text("Jump here!", NamedTextColor.YELLOW));
            entity.setBillboard(Display.Billboard.VERTICAL);
            entity.setBackgroundColor(Color.RED);
            entity.setVisibleByDefault(true);
        });

        return world;
    }
}

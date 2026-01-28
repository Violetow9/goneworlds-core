package com.goneworlds.core.daemon.map.lobby;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.starting.StartingBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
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
}

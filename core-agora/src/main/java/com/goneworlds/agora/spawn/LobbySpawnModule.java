package com.goneworlds.agora.spawn;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 12/2/25
 */

public class LobbySpawnModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(LobbySpawnService.class).in(Singleton.class);
    }

    @Provides
    @Singleton
    public LobbySpawn provideLobbySpawn(Plugin plugin) {
        World world = plugin.getServer().getWorlds().getFirst();
        return new LobbySpawn(world.getSpawnLocation());
    }
}

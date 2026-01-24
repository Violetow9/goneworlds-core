package com.goneworlds.core.daemon.phase.running;

import com.goneworlds.core.daemon.map.lobby.LobbyMapBinding;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class UnloadWorldStartingPhaseObserver implements PhaseObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(UnloadWorldStartingPhaseObserver.class);

    private final Plugin plugin;
    private final World world;

    @Inject
    public UnloadWorldStartingPhaseObserver(Plugin plugin, @LobbyMapBinding World world) {
        this.plugin = plugin;
        this.world = world;
    }

    @Override
    public void onStart() {

    }

    @Override
    public void onEnd() {
        while (this.plugin.getServer().isTickingWorlds()) {
            try {
                LOGGER.info("Ticking Worlds!");
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        LOGGER.info("Unloading world {}", this.world.getName());
        this.plugin.getServer().unloadWorld(this.world, false);
        LOGGER.info("Unloaded World {}", this.world.getName());
    }
}

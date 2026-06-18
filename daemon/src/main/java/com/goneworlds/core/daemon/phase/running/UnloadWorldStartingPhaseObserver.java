package com.goneworlds.core.daemon.phase.running;

import com.goneworlds.core.daemon.map.game.GameMap;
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
    private final GameMap gameMap;

    @Inject
    public UnloadWorldStartingPhaseObserver(Plugin plugin, GameMap gameMap) {
        this.plugin = plugin;
        this.gameMap = gameMap;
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
        LOGGER.info("Unloading world {}", this.gameMap.worldName());
        World world = this.plugin.getServer().getWorld(this.gameMap.worldName());
        if (world == null) {
            LOGGER.warn("World {} not found, cannot unload", this.gameMap.worldName());
            return;
        }
        this.plugin.getServer().unloadWorld(world, false);
        LOGGER.info("Unloaded World {}", this.gameMap.worldName());
    }
}

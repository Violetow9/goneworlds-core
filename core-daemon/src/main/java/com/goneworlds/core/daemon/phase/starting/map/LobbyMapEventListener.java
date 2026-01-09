package com.goneworlds.core.daemon.phase.starting.map;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockCanBuildEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 17/01/2025
 */

@Singleton
public class LobbyMapEventListener implements Listener {
    private final LobbyMap lobbyMap;

    @Inject
    public LobbyMapEventListener(LobbyMap lobbyMap) {
        this.lobbyMap = lobbyMap;
    }

    private boolean isInLobbyWorld(@NotNull World world) {
        return this.lobbyMap.world().getName().equals(world.getName());
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (isInLobbyWorld(event.getBlock().getWorld())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        if (isInLobbyWorld(event.getBlock().getWorld())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onBlockCanBuild(BlockCanBuildEvent event) {
        if (isInLobbyWorld(event.getBlock().getWorld())) {
            event.setBuildable(false);
        }
    }
}

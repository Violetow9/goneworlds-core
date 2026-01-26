package com.goneworlds.core.daemon.revive.area;

import io.papermc.paper.event.world.border.WorldBorderBoundsChangeEvent;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class ReviveAreaBorderListener implements Listener {

    @EventHandler
    public void onBorderChange(WorldBorderBoundsChangeEvent event) {
        World world = event.getWorld();
        
    }
}

package com.goneworlds.core.daemon.phase.running;

import com.google.inject.Singleton;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.metadata.MetadataValue;

import java.util.List;

@Singleton
public class RunningPreventionListener implements Listener {

    @EventHandler
    public void onBreakBlock(BlockBreakEvent event) {
        Block block = event.getBlock();
        List<MetadataValue> unbreakable = block.getMetadata("GW_BREAKABLE");
        if (unbreakable.isEmpty()) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent event) {
        event.setCancelled(true);
    }
}

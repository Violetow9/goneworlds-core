package com.goneworlds.core.daemon.revive.visual;

import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.revive.area.ReviveAreaRepository;
import com.goneworlds.core.daemon.revive.visual.area.ReviveAreaVisualService;
import com.goneworlds.core.daemon.revive.visual.progression.ReviveTargetVisualService;
import lombok.RequiredArgsConstructor;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;

@RequiredArgsConstructor
public class ReviveVisualPhaseObserver implements PhaseObserver {
    private final Plugin plugin;
    private final ReviveAreaVisualService areaVisualService;
    private final ReviveTargetVisualService targetVisualService;
    private final ReviveAreaRepository areaRepository;
    private final GameMap gameMap;

    @Override
    public void onStart() {
        World world = this.plugin.getServer().getWorld(this.gameMap.worldName());
        if (world == null) {
            throw new IllegalStateException("World not found: " + this.gameMap.worldName());
        }
        areaVisualService.initialize(world, areaRepository);
    }

    @Override
    public void onEnd() {
        areaVisualService.shutdown();
        targetVisualService.shutdown();
    }
}
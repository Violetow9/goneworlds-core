package com.goneworlds.core.daemon.border;

import com.goneworlds.core.bukkit.scheduler.CountdownTask;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.map.game.GameMapCity;
import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 13/07/2024
 */

@Singleton
public class BorderShrinkCountdownTask implements CountdownTask {
    private static final Logger LOGGER = LoggerFactory.getLogger(BorderShrinkCountdownTask.class);

    private final Plugin plugin;
    private final TaskService taskService;
    private final PhaseConfig phaseConfig;
    private final GameMap gameMap;
    private final GameMapCity borderCenterCity;

    @Inject
    public BorderShrinkCountdownTask(
            Plugin plugin,
            TaskService taskService,
            PhaseConfig phaseConfig,
            GameMap gameMap,
            @BorderBinding GameMapCity borderCenterCity
    ) {
        this.plugin = plugin;
        this.taskService = taskService;
        this.gameMap = gameMap;
        this.phaseConfig = phaseConfig;
        this.borderCenterCity = borderCenterCity;
    }

    @Override
    public void onTick(int tick) {
        this.plugin.getServer().getPluginManager().callEvent(new BorderShrinkCountdownEvent(tick));
    }

    @Override
    public void complete() {
        this.taskService.newSyncTask(() -> {
            this.plugin.getServer().getPluginManager().callEvent(new BorderShrinkStartEvent());
            World world = this.plugin.getServer().getWorld(this.gameMap.worldName());
            if (world == null) {
                LOGGER.error("Game world {} not found for border shrink", this.gameMap.worldName());
                return;
            }
            double targetSize = this.borderCenterCity.radius() * 2;
            world.getWorldBorder().setSize(
                    targetSize,
                    TimeUnit.SECONDS,
                    this.phaseConfig.running().border().secondsToFullyShrink()
            );
        }).execute();
    }
}

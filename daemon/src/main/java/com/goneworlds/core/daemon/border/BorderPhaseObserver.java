package com.goneworlds.core.daemon.border;

import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.map.game.GameMapCity;
import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import lombok.RequiredArgsConstructor;
import org.bukkit.World;
import org.bukkit.WorldBorder;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 22/01/2025
 */

@RequiredArgsConstructor
public class BorderPhaseObserver implements PhaseObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(BorderPhaseObserver.class);

    private final Plugin plugin;
    private final PhaseConfig phaseConfig;
    private final GameMap gameMap;
    private final GameMapCity borderCenterCity;
    private final Timer timer;

    @Override
    public void onStart() {
        World world = this.plugin.getServer().getWorld(this.gameMap.worldName());
        if (world == null) {
            LOGGER.error("World {} not found for border setup", this.gameMap.worldName());
            return;
        }

        double initialSize = this.gameMap.bounds().maxDistanceFrom(
                this.borderCenterCity.center().x(),
                this.borderCenterCity.center().z()
        ) * 2;

        WorldBorder border = world.getWorldBorder();
        border.setCenter(this.borderCenterCity.center().x(), this.borderCenterCity.center().z());
        border.setSize(initialSize);
        border.setDamageAmount(1.0);
        border.setDamageBuffer(5.0);
        border.setWarningDistance(15);
        border.setWarningTime(10);

        this.timer.start();
    }

    @Override
    public void onEnd() {
        World world = this.plugin.getServer().getWorld(this.gameMap.worldName());
        if (world == null) {
            LOGGER.error("World {} not found for border teardown", this.gameMap.worldName());
            return;
        }
        WorldBorder border = world.getWorldBorder();
        border.setSize(border.getSize());

        try {
            this.timer.stop();
        } catch (IllegalStateException e) {
            LOGGER.info("Timer already stopped");
        }
    }
}

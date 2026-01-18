package com.goneworlds.core.daemon.border;

import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 22/01/2025
 */

@RequiredArgsConstructor
public class BorderPhaseObserver implements PhaseObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(BorderPhaseObserver.class);

    private final PhaseConfig phaseConfig;
    private final Border border;
    private final Timer timer;

    @Override
    public void onStart() {
        this.border.size(this.phaseConfig.running().border().startingSize());
        this.timer.start();
    }

    @Override
    public void onEnd() {
        this.border.size(this.border.size());
        try {
            this.timer.stop();
        } catch (IllegalStateException e) {
            LOGGER.info("Timer already stopped");
        }
    }
}

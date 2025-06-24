package com.goneworlds.daemon.phase.running.border;

import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.daemon.phase.PhaseObserver;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 22/01/2025
 */

@RequiredArgsConstructor
public class BorderPhaseObserver implements PhaseObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(BorderPhaseObserver.class);

    private final BorderConfig borderConfig;
    private final Border border;
    private final Timer timer;

    @Override
    public void onStart() {
        this.border.size(this.borderConfig.startingSize());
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

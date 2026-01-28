package com.goneworlds.core.daemon.phase;

import com.goneworlds.core.bukkit.scheduler.Timer;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 24/01/2025
 */

@RequiredArgsConstructor
public class TimerPhaseObserver implements PhaseObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(TimerPhaseObserver.class);

    private final Timer timer;

    @Override
    public void onStart() {
        this.timer.start();
    }

    @Override
    public void onEnd() {
        try {
            this.timer.stop();
        } catch (IllegalStateException e) {
            LOGGER.warn("Timer already stopped");
        }
    }
}

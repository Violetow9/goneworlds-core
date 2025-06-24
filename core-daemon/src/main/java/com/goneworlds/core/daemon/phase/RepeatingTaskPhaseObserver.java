package com.goneworlds.core.daemon.phase;

import com.goneworlds.core.bukkit.scheduler.RepeatingTask;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 24/01/2025
 */

@RequiredArgsConstructor
public class RepeatingTaskPhaseObserver implements PhaseObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(RepeatingTaskPhaseObserver.class);

    private final RepeatingTask task;

    @Override
    public void onStart() {
        this.task.start();
    }

    @Override
    public void onEnd() {
        try {
            this.task.stop();
        } catch (IllegalStateException e) {
            LOGGER.warn("Task already stopped");
        }
    }
}

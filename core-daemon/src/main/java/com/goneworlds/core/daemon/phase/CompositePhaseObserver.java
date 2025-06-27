package com.goneworlds.core.daemon.phase;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

/**
 * Created by Violetow9 on 6/18/25
 */

@RequiredArgsConstructor
public class CompositePhaseObserver implements PhaseObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(CompositePhaseObserver.class);

    private final Set<PhaseObserver> observers;

    @Override
    public void onStart() {
        for (PhaseObserver observer : this.observers) {
            LOGGER.debug("Notifying start observer: {}", observer.getClass().getSimpleName());
            observer.onStart();
        }
    }

    @Override
    public void onEnd() {
        for (PhaseObserver observer : this.observers) {
            LOGGER.debug("Notifying end observer: {}", observer.getClass().getSimpleName());
            observer.onEnd();
        }
    }
}

package com.goneworlds.core.daemon.phase;

import lombok.RequiredArgsConstructor;

import java.util.Set;

/**
 * Created by Violetow9 on 6/18/25
 */

@RequiredArgsConstructor
public class CompositePhaseObserver implements PhaseObserver {
    private final Set<PhaseObserver> observers;

    @Override
    public void onStart() {
        for (PhaseObserver observer : this.observers) {
            observer.onStart();
        }
    }

    @Override
    public void onEnd() {
        for (PhaseObserver observer : this.observers) {
            observer.onEnd();
        }
    }
}

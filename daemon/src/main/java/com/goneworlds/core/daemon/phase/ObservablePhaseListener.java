package com.goneworlds.core.daemon.phase;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.Map;

/**
 * Created by Violetow9 on 6/18/25
 */

@Singleton
public class ObservablePhaseListener implements Listener {
    private final Map<Phase, PhaseObserver> phaseMap;

    @Inject
    public ObservablePhaseListener(Map<Phase, PhaseObserver> phaseMap) {
        this.phaseMap = phaseMap;
    }

    @EventHandler
    public void onStart(PhaseStartEvent event) {
        Phase phase = event.getPhase();
        PhaseObserver phaseObserver = this.phaseMap.get(phase);
        if (phaseObserver == null) {
            return;
        }
        phaseObserver.onStart();
    }

    @EventHandler
    public void onEnd(PhaseEndEvent event) {
        Phase phase = event.getPhase();
        PhaseObserver phaseObserver = this.phaseMap.get(phase);
        if (phaseObserver == null) {
            return;
        }
        phaseObserver.onEnd();
    }
}

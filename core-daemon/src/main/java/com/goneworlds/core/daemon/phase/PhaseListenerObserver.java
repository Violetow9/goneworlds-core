package com.goneworlds.core.daemon.phase;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Listener;

import java.util.List;

/**
 * Created by Violetow9 on 6/18/25
 */

@RequiredArgsConstructor
public class PhaseListenerObserver implements PhaseObserver {
    private final ListenerRegistrationService listenerRegistrationService;
    private final List<Listener> listeners;

    @Override
    public void onStart() {
        for (Listener listener : this.listeners) {
            this.listenerRegistrationService.registerListener(listener);
        }
    }

    @Override
    public void onEnd() {
        for (Listener listener : this.listeners) {
            this.listenerRegistrationService.unregisterListener(listener);
        }
    }
}

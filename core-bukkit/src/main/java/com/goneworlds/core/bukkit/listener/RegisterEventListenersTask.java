package com.goneworlds.core.bukkit.listener;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.Inject;
import org.bukkit.event.Listener;

import java.util.Set;

/**
 * Created by Violetow9 on 16/01/2025
 */

public class RegisterEventListenersTask implements PostLoadTask {
    private final ListenerRegistrationService listenerRegistrationService;
    private final Set<Listener> listeners;

    @Inject
    public RegisterEventListenersTask(ListenerRegistrationService listenerRegistrationService,
                                      Set<Listener> listeners) {
        this.listenerRegistrationService = listenerRegistrationService;
        this.listeners = listeners;
    }

    @Override
    public void run() {
        for (Listener listener : this.listeners) {
            this.listenerRegistrationService.registerListener(listener);
        }
    }
}

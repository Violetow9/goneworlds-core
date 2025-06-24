package com.goneworlds.core.common.server;

import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

/**
 * Created by Violetow9 (Paquito) on 08/05/2024
 */

public class ServerService {
    private final Set<ServerStateChangeObserver> stateChangeObservers;
    private ServerState currentState;

    @Inject
    public ServerService(Set<ServerStateChangeObserver> stateChangeObservers) {
        this.stateChangeObservers = stateChangeObservers;
    }

    public void changeState(@NotNull ServerState newState) {
        for (ServerStateChangeObserver stateChangeObserver : this.stateChangeObservers) {
            stateChangeObserver.onStateChange(this.currentState, newState);
        }
        this.currentState = newState;
    }
}

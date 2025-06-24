package com.goneworlds.core.bukkit.listener;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.event.Listener;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 13/06/2024
 */

public class ListenerRegistrationService {
    private final ListenerRegistrationStrategy listenerRegistrationStrategy;

    @Inject
    public ListenerRegistrationService(ListenerRegistrationStrategy listenerRegistrationStrategy) {
        this.listenerRegistrationStrategy = listenerRegistrationStrategy;
    }

    public void registerListener(@NotNull Listener listener) {
        Preconditions.checkNotNull(listener);
        this.listenerRegistrationStrategy.register(listener);
    }

    public void unregisterListener(@NotNull Listener listener) {
        Preconditions.checkNotNull(listener);
        this.listenerRegistrationStrategy.unregister(listener);
    }
}

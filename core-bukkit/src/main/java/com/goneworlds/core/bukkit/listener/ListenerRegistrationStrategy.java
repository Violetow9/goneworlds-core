package com.goneworlds.core.bukkit.listener;

import org.bukkit.event.Listener;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 13/06/2024
 */

public interface ListenerRegistrationStrategy {
    void register(@NotNull Listener listener);

    void unregister(@NotNull Listener listener);
}

package com.goneworlds.core.bukkit.message;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 15/02/2025
 */

public interface MessageBroadcaster {
    void broadcastMessage(@NotNull Component message);
}

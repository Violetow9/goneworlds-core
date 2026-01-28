package com.goneworlds.core.daemon.team;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 5/27/25
 */

public interface TeamMessageBroadcaster {
    void broadcastMessage(@NotNull Team team, @NotNull Component message);

    void broadcastActionBar(@NotNull Team team, @NotNull Component actionBarMessage);

    void broadcastTitle(@NotNull Team team, @NotNull Title title);
}

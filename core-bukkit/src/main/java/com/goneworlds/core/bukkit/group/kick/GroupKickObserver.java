package com.goneworlds.core.bukkit.group.kick;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/01/2025
 */

public interface GroupKickObserver {
    void onKick(@NotNull UUID playerId, @NotNull UUID targetId);
}

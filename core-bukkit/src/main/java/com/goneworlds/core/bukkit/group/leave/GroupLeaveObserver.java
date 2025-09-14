package com.goneworlds.core.bukkit.group.leave;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 13/09/2025
 */

public interface GroupLeaveObserver {
    void onLeave(@NotNull UUID playerId);
}

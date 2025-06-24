package com.goneworlds.core.hermes.player.join;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/01/2025
 */

public interface PlayerServerJoinStrategy {
    void onPlayerServerJoin(@NotNull UUID playerId, @NotNull String serverId);
}

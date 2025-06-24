package com.goneworlds.core.agora.lobbyselector;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 09/01/2025
 */

public interface LobbySelectorJoinStrategy {
    @NotNull LobbySelectorJoinResult joinLobby(@NotNull UUID playerId, @NotNull String serverId);
}

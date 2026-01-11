package com.goneworlds.core.daemon.phase.ending;

import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 on 10/01/2026
 */

public interface EndingLobbyTeleporter {
    void teleportPlayersToLobby(@NotNull Set<UUID> playerIds);
}

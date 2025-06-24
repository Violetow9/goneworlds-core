package com.goneworlds.core.hermes.server.fallback;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 05/01/2025
 */

public interface FallbackServerService {
    @NotNull String findFallbackServer(@NotNull UUID playerId);
}

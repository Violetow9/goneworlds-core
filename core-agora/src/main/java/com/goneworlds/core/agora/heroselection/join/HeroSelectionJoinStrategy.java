package com.goneworlds.core.agora.heroselection.join;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 30/06/2025
 */

public interface HeroSelectionJoinStrategy {
    @NotNull CompletableFuture<HeroSelectionJoinHandler> join(@NotNull UUID playerId);
}

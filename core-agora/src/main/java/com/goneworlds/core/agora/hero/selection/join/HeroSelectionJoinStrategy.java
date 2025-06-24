package com.goneworlds.core.agora.hero.selection.join;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface HeroSelectionJoinStrategy {
    @NotNull CompletableFuture<HeroSelectionJoinResult> join(@NotNull UUID playerId);
}

package com.goneworlds.core.agora.hero.selection.leave;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface HeroSelectionLeaveStrategy {
    @NotNull CompletableFuture<Void> leave(@NotNull UUID playerId);
}

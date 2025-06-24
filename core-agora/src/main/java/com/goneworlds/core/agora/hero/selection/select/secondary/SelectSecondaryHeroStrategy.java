package com.goneworlds.core.agora.hero.selection.select.secondary;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface SelectSecondaryHeroStrategy {
    @NotNull CompletableFuture<Void> selectSecondaryHero(@NotNull UUID playerId, @NotNull String heroId);
}

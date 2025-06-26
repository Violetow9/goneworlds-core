package com.goneworlds.core.agora.hero.selection.select.tertiary;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface SelectTertiaryHeroStrategy {
    @NotNull CompletableFuture<Void> selectTertiaryHero(@NotNull UUID playerId, @NotNull String heroId);
}

package com.goneworlds.core.agora.hero.selection.select.primary;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface SelectPrimaryHeroStrategy {
    @NotNull CompletableFuture<Void> selectPrimaryHero(@NotNull UUID playerId, @NotNull String heroId);
}

package com.goneworlds.core.agora.hero.selection.select;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface SelectHeroStrategy {
    @NotNull CompletableFuture<Void> selectHero(
            @NotNull UUID playerId,
            @NotNull String heroId,
            @NotNull SelectHeroPriority priority
    );
}

package com.goneworlds.core.agora.hero.selection.confirm;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public interface HeroSelectionConfirmStrategy {
    @NotNull CompletableFuture<Void> confirmHeroSelection(@NotNull UUID playerId);
}

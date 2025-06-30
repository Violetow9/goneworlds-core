package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.agora.hero.selection.HeroSelection;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 30/06/2025
 */

public interface HeroSelectionJoinStrategy {
    @NotNull CompletableFuture<HeroSelection> join(@NotNull UUID playerId);
}

package com.goneworlds.agora.heroselection.leave;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface LeaveStrategy {
    @NotNull CompletableFuture<Void> leaveHeroSelection(@NotNull UUID playerId);
}

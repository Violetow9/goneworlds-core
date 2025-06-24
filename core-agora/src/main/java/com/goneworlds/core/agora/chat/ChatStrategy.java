package com.goneworlds.core.agora.chat;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 11/01/2025
 */

public interface ChatStrategy {
    @NotNull CompletableFuture<Void> playerChat(@NotNull Chat chat);
}

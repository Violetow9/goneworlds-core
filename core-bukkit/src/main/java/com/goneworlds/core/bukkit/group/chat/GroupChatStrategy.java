package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.proto.astraeus.group.SendChatResponse;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 1/14/25
 */

public interface GroupChatStrategy {
    @NotNull CompletableFuture<SendChatResponse> chat(@NotNull UUID playerId, @NotNull String message);
}

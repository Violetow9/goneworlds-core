package com.goneworlds.core.agora.chat;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 14/05/2024
 */

public record Chat(
        @NotNull String serverId,
        @NotNull UUID playerId,
        @NotNull String playerName,
        @NotNull String message
) {
}

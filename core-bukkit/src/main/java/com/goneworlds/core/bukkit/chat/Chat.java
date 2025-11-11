package com.goneworlds.core.bukkit.chat;

import com.goneworlds.core.bukkit.player.PlayerProfile;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 14/05/2024
 */

public record Chat(
        @NotNull String serverId,
        @NotNull PlayerProfile profile,
        @NotNull String message
) {
}

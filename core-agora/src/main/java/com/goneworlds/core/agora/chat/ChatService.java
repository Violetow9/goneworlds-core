package com.goneworlds.core.agora.chat;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/01/2025
 */

public interface ChatService {
    void playerChat(@NotNull Player player, @NotNull String message);
}

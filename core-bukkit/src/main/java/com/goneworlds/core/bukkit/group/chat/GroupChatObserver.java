package com.goneworlds.core.bukkit.group.chat;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public interface GroupChatObserver {
    void onChat(@NotNull UUID senderId, @NotNull String message);
}

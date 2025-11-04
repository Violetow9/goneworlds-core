package com.goneworlds.core.bukkit.chat;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/4/25
 */

public interface ChatObserver {
    void onChat(@NotNull Chat chat);
}

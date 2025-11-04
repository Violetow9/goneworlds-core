package com.goneworlds.core.bukkit.chat;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/4/25
 */

public interface ChatFormatter {
    @NotNull Component formatMessage(@NotNull Chat chat);
}

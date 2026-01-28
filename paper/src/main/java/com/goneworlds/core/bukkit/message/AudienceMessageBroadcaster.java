package com.goneworlds.core.bukkit.message;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 15/02/2025
 */

@RequiredArgsConstructor
public class AudienceMessageBroadcaster implements MessageBroadcaster {
    private final Audience audience;

    @Override
    public void broadcastMessage(@NotNull Component message) {
        this.audience.sendMessage(message);
    }
}

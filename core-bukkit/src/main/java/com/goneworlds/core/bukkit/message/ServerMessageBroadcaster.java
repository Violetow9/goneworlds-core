package com.goneworlds.core.bukkit.message;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 15/02/2025
 */

@RequiredArgsConstructor
public class ServerMessageBroadcaster implements MessageBroadcaster {
    private final Server server;

    @Override
    public void broadcastMessage(@NotNull Component message) {
        this.server.sendMessage(message);
    }
}

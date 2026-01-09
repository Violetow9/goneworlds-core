package com.goneworlds.core.bukkit.chat;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import io.papermc.paper.event.player.AsyncChatEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 11/01/2025
 */

@Singleton
public class ChatEventListener implements Listener {
    private final ChatService chatService;

    @Inject
    public ChatEventListener(ChatService chatService) {
        this.chatService = chatService;
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onChat(AsyncChatEvent event) {
        String message = event.signedMessage().message();
        this.chatService.playerChat(event.getPlayer(), message);
        event.setCancelled(true);
    }
}

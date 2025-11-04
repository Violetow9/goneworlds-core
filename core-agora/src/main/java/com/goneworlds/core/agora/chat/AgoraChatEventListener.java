package com.goneworlds.core.agora.chat;

import com.goneworlds.core.bukkit.chat.ChatBroadcaster;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 11/4/25
 */

public class AgoraChatEventListener implements Listener {
    private final ChatBroadcaster chatBroadcaster;

    @Inject
    public AgoraChatEventListener(ChatBroadcaster chatBroadcaster) {
        this.chatBroadcaster = chatBroadcaster;
    }

    @EventHandler
    public void onChat(AgoraChatEvent event) {
        this.chatBroadcaster.broadcastChat(event.getChat());
    }
}

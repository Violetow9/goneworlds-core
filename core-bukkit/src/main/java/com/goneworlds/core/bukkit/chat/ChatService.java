package com.goneworlds.core.bukkit.chat;

import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.server.ServerId;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class ChatService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ChatService.class);

    private final String serverId;
    private final TaskService taskService;
    private final PlayerService playerService;
    private final ChatBroadcaster chatBroadcaster;
    private final Set<ChatObserver> chatObservers;

    @Inject
    public ChatService(
            @ServerId String serverId,
            TaskService taskService,
            PlayerService playerService,
            ChatBroadcaster chatBroadcaster,
            Set<ChatObserver> chatObservers
    ) {
        this.serverId = serverId;
        this.taskService = taskService;
        this.playerService = playerService;
        this.chatObservers = chatObservers;
        this.chatBroadcaster = chatBroadcaster;
    }

    public void playerChat(@NotNull Player player, @NotNull String message) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());
        Preconditions.checkNotNull(message);

        PlayerProfile profile = this.playerService.getProfileById(player.getUniqueId()).orElse(null);
        if (profile == null) {
            LOGGER.warn("PlayerProfile not found for playerId {}", player.getUniqueId());
            return;
        }

        Chat chat = new Chat(this.serverId, profile, message);

        this.taskService.newSyncTask(() -> {
            if (profile.punishments().isMuted()) {
                player.sendMessage(text(
                        "You are muted and cannot send messages.",
                        NamedTextColor.RED)
                );
                return;
            }

            this.chatBroadcaster.broadcastChat(chat);
            this.chatObservers.forEach(chatObserver -> chatObserver.onChat(chat));
        }).execute();
    }
}

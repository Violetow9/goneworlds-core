package com.goneworlds.agora.chat;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.server.ServerId;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class ChatService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ChatService.class);

    private final String serverId;
    private final TaskService taskService;
    private final ChatStrategy chatStrategy;

    @Inject
    public ChatService(
            @ServerId String serverId,
            TaskService taskService,
            ChatStrategy chatStrategy
    ) {
        this.serverId = serverId;
        this.taskService = taskService;
        this.chatStrategy = chatStrategy;
    }

    public void playerChat(@NotNull Player player, @NotNull String message) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(message);
        Preconditions.checkArgument(player.isConnected());

        Chat chat = new Chat(
                this.serverId,
                player.getUniqueId(),
                player.getName(),
                message
        );

        this.chatStrategy.playerChat(chat)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((unused, throwable) -> {
                    if (throwable == null) {
                        LOGGER.error("Player {} has been sent to {}", player, message);
                        return;
                    }
                    this.taskService.newSyncTask(() -> {
                        if (!player.isConnected()) {
                            LOGGER.warn(
                                    "Player {} is no longer connected, cannot send chat error message",
                                    player.getUniqueId()
                            );
                            return;
                        }
                        player.sendMessage(text(
                                "An error occurred while sending the message.",
                                NamedTextColor.RED)
                        );
                        LOGGER.warn(
                                "An error occurred while sending the message for player {}",
                                player.getUniqueId(),
                                throwable
                        );
                    }).execute();
                });
    }
}

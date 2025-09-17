package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.InternalErrorGroupMessage;
import com.goneworlds.core.bukkit.group.NotInGroupMessage;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.proto.astraeus.group.SendChatResponse;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupChatService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupChatService.class);

    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final GroupMessageSender groupMessageSender;
    private final GroupChatStrategy groupChatStrategy;

    @Inject
    public GroupChatService(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            GroupMessageSender groupMessageSender,
            GroupChatStrategy groupChatStrategy
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.groupMessageSender = groupMessageSender;
        this.groupChatStrategy = groupChatStrategy;
    }

    public void playerChat(
            @NotNull Player player,
            @NotNull String message
    ) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(message);
        Preconditions.checkArgument(player.isConnected());

        this.groupChatStrategy.chat(player.getUniqueId(), message)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to send a group chat message",
                                player.getUniqueId(),
                                throwable
                        );
                        return;
                    }

                    if (response.hasSuccess()) {
                        return;
                    }

                    if (response.hasError()) {
                        SendChatResponse.Error error = response.getError();
                        if (error.hasNotInGroup()) {
                            this.groupMessageSender.sendGroupMessage(
                                    player,
                                    new NotInGroupMessage()
                            );
                            return;
                        }

                        this.groupMessageSender.sendGroupMessage(
                                player,
                                new InternalErrorGroupMessage()
                        );
                    }

                    LOGGER.error("Received RESPONSE_NOT_SET from group chat strategy for player {}", player.getUniqueId());
                    this.groupMessageSender.sendGroupMessage(
                            player,
                            new InternalErrorGroupMessage()
                    );
                }).execute());
    }

    public void groupMemberChat(
            @NotNull UUID receiverId,
            @NotNull String senderName,
            @NotNull String message
    ) {
        Preconditions.checkNotNull(receiverId);
        Preconditions.checkNotNull(senderName);
        Preconditions.checkNotNull(message);

        Player player = this.playerAdapter.fromUuid(receiverId).orElseThrow();

        this.groupMessageSender.sendGroupMessage(
                player,
                new ChatGroupMessage(senderName, message)
        );
    }
}

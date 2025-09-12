package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.Group;
import com.goneworlds.core.bukkit.group.GroupMember;
import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.GroupRepository;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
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

    private final PlayerAdapter playerAdapter;
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;
    private final GroupChatStrategy groupChatStrategy;

    @Inject
    public GroupChatService(
            PlayerAdapter playerAdapter,
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender,
            GroupChatStrategy groupChatStrategy
    ) {
        this.playerAdapter = playerAdapter;
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
        this.groupChatStrategy = groupChatStrategy;
    }

    public void playerChat(
            @NotNull Player sender,
            @NotNull String message
    ) {
        Preconditions.checkNotNull(sender);
        Preconditions.checkNotNull(message);
        Preconditions.checkArgument(sender.isConnected());

        UUID senderId = sender.getUniqueId();

        if (!this.groupRepository.isInGroup(senderId)) {
            throw new IllegalArgumentException("Player is not in a group");
        }

        this.groupChatStrategy.playerChat(senderId, message)
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    LOGGER.error(
                            "An error occurred while trying to send a group chat message for player {}",
                            senderId,
                            throwable
                    );
                    return null;
                });
    }

    public void groupMemberChat(
            @NotNull UUID receiverId,
            @NotNull UUID senderId,
            @NotNull String message
    ) {
        Preconditions.checkNotNull(receiverId);
        Preconditions.checkNotNull(senderId);
        Preconditions.checkNotNull(message);

        Player player = this.playerAdapter.fromUuid(receiverId)
                .orElseThrow(() -> new IllegalArgumentException("Player is not online"));

        Group group = this.groupRepository.getByPlayerId(receiverId)
                .orElseThrow(() -> new IllegalArgumentException("Player is not in a group"));

        GroupMember senderMember = group.getMember(senderId)
                .orElseThrow(() -> new IllegalArgumentException("Sender is not in a group"));

        this.groupMessageSender.sendGroupMessage(
                player,
                new ChatGroupMessage(senderMember.name(), message)
        );
    }
}

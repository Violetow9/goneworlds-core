package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.*;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupChatService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupChatService.class);

    private final PlayerAdapter playerAdapter;
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;
    private final Set<GroupChatObserver> groupChatObservers;

    @Inject
    public GroupChatService(
            PlayerAdapter playerAdapter,
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender,
            Set<GroupChatObserver> groupChatObservers
    ) {
        this.playerAdapter = playerAdapter;
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
        this.groupChatObservers = groupChatObservers;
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
            this.groupMessageSender.sendGroupMessage(sender, new NotInGroupMessage());
            return;
        }

        this.groupMessageSender.sendGroupMessage(
                sender,
                new ChatGroupMessage(
                        sender.getName(),
                        message
                )
        );

        for (GroupChatObserver chatObserver : this.groupChatObservers) {
            chatObserver.onChat(senderId, message);
        }
    }

    public void groupMemberChat(
            @NotNull UUID receiverId,
            @NotNull UUID senderId,
            @NotNull String message
    ) {
        Preconditions.checkNotNull(receiverId);
        Preconditions.checkNotNull(senderId);
        Preconditions.checkNotNull(message);

        Player player = this.playerAdapter.fromUuid(receiverId).orElseThrow();
        Group group = this.groupRepository.getByPlayerId(receiverId).orElseThrow();
        GroupMember senderMember = group.getMember(senderId).orElseThrow();

        this.groupMessageSender.sendGroupMessage(
                player,
                new ChatGroupMessage(senderMember.name(), message)
        );
    }
}

package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.MemberChatMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupMemberSendChatRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final GroupChatService groupChatService;

    @Inject
    public GroupMemberSendChatRabbitConsumer(TaskService taskService,
                                             PlayerAdapter playerAdapter,
                                             GroupChatService groupChatService) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.groupChatService = groupChatService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MemberChatMessage memberChatMessage;
        try {
            memberChatMessage = MemberChatMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
        UUID playerId = UUID.fromString(memberChatMessage.getPlayerId());
        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.groupChatService.groupMemberChat(player, memberChatMessage.getGroupMemberName(), memberChatMessage.getMessage());
        }).execute();
    }
}

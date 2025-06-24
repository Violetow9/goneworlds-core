package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.InvitationReceivedMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationReceivedRabbitMessage implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final GroupInviteService groupInviteService;

    @Inject
    public GroupInvitationReceivedRabbitMessage(TaskService taskService,
                                                PlayerAdapter playerAdapter,
                                                GroupInviteService groupInviteService) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.groupInviteService = groupInviteService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        InvitationReceivedMessage invitationReceivedMessage;
        try {
            invitationReceivedMessage = InvitationReceivedMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            UUID playerId = UUID.fromString(invitationReceivedMessage.getPlayerId());
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.groupInviteService.playerReceiveInvitation(player, invitationReceivedMessage.getInviterName());
        }).execute();
    }
}

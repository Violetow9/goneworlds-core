package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.InvitationReceived;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationReceivedRabbitMessage implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final GroupInviteService groupInviteService;

    @Inject
    public GroupInvitationReceivedRabbitMessage(
            TaskService taskService,
            GroupInviteService groupInviteService
    ) {
        this.taskService = taskService;
        this.groupInviteService = groupInviteService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        InvitationReceived invitationReceived;
        try {
            invitationReceived = InvitationReceived.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(invitationReceived.getPlayerId());
        String inviterName = invitationReceived.getInviterName();

        this.taskService
                .newSyncTask(() -> this.groupInviteService.playerReceiveInvitation(playerId, inviterName))
                .execute();
    }
}

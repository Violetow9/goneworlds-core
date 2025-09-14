package com.goneworlds.core.bukkit.group.invitation.expire;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.InvitationExpired;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 20/01/2025
 */

public class GroupInvitationExpireRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final GroupInvitationExpireService groupInvitationExpireService;

    @Inject
    public GroupInvitationExpireRabbitConsumer(
            TaskService taskService,
            GroupInvitationExpireService groupInvitationExpireService
    ) {
        this.taskService = taskService;
        this.groupInvitationExpireService = groupInvitationExpireService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        InvitationExpired invitationExpired;
        try {
            invitationExpired = InvitationExpired.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(invitationExpired.getPlayerId());
        String inviteeName = invitationExpired.getInviteeName();
        this.taskService
                .newSyncTask(() -> this.groupInvitationExpireService.invitationExpire(playerId, inviteeName))
                .execute();
    }
}

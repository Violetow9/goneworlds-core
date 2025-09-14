package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.MemberInvite;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupMemberInviteRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final GroupInviteService groupInviteService;

    @Inject
    public GroupMemberInviteRabbitConsumer(
            TaskService taskService,
            GroupInviteService groupInviteService
    ) {
        this.taskService = taskService;
        this.groupInviteService = groupInviteService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MemberInvite memberInvite;
        try {
            memberInvite = MemberInvite.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(memberInvite.getPlayerId());
        UUID inviterId = UUID.fromString(memberInvite.getInviterId());
        String inviteeName = memberInvite.getInviteeName();

        this.taskService.newSyncTask(() -> this.groupInviteService.groupMemberInvitePlayer(
                playerId, inviterId, inviteeName)
        ).execute();
    }
}

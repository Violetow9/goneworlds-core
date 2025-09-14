package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.MemberLeave;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupMemberLeaveRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final GroupLeaveService groupLeaveService;

    @Inject
    public GroupMemberLeaveRabbitConsumer(
            TaskService taskService,
            GroupLeaveService groupLeaveService
    ) {
        this.taskService = taskService;
        this.groupLeaveService = groupLeaveService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MemberLeave memberLeave;
        try {
            memberLeave = MemberLeave.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(memberLeave.getPlayerId());
        UUID leaverId = UUID.fromString(memberLeave.getLeaverId());
        this.taskService
                .newSyncTask(() -> this.groupLeaveService.groupMemberLeave(playerId, leaverId))
                .execute();
    }
}

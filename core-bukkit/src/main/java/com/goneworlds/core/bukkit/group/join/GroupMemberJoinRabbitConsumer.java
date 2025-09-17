package com.goneworlds.core.bukkit.group.join;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.GroupMemberJoinedEvent;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupMemberJoinRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final GroupJoinService groupJoinService;

    @Inject
    public GroupMemberJoinRabbitConsumer(
            TaskService taskService,
            GroupJoinService groupJoinService
    ) {
        this.taskService = taskService;
        this.groupJoinService = groupJoinService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        GroupMemberJoinedEvent event;
        try {
            event = GroupMemberJoinedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(event.getPlayerId());
        String memberName = event.getMemberName();

        this.taskService
                .newSyncTask(() -> this.groupJoinService.groupMemberJoin(playerId, memberName))
                .execute();
    }
}

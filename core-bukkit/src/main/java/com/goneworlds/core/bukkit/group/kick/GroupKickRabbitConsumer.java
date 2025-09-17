package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.GroupMemberKickedEvent;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupKickRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final GroupKickService groupKickService;

    @Inject
    public GroupKickRabbitConsumer(
            TaskService taskService,
            GroupKickService groupKickService
    ) {
        this.taskService = taskService;
        this.groupKickService = groupKickService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        GroupMemberKickedEvent event;
        try {
            event = GroupMemberKickedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(event.getPlayerId());
        String kickedPlayerName = event.getMemberName();

        this.taskService
                .newSyncTask(() -> this.groupKickService.memberKicked(playerId, kickedPlayerName))
                .execute();
    }
}

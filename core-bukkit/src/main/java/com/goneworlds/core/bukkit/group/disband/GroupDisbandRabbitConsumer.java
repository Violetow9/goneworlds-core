package com.goneworlds.core.bukkit.group.disband;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.GroupDisband;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class GroupDisbandRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final GroupDisbandService groupDisbandService;

    @Inject
    public GroupDisbandRabbitConsumer(
            TaskService taskService,
            GroupDisbandService groupDisbandService
    ) {
        this.taskService = taskService;
        this.groupDisbandService = groupDisbandService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        GroupDisband groupDisband;
        try {
            groupDisband = GroupDisband.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(groupDisband.getPlayerId());
        this.taskService
                .newSyncTask(() -> this.groupDisbandService.disband(playerId))
                .execute();
    }
}

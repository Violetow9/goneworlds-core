package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.MemberKick;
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
        MemberKick memberKick;
        try {
            memberKick = MemberKick.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(memberKick.getPlayerId());
        UUID kickedPlayerId = UUID.fromString(memberKick.getKickedPlayerId());

        this.taskService
                .newSyncTask(() -> this.groupKickService.leaderKickMember(playerId, kickedPlayerId))
                .execute();
    }
}

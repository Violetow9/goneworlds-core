package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.MemberKickMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupKickRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final GroupKickService groupKickService;

    @Inject
    public GroupKickRabbitConsumer(TaskService taskService,
                                   PlayerAdapter playerAdapter,
                                   GroupKickService groupKickService) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.groupKickService = groupKickService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MemberKickMessage memberKickMessage;
        try {
            memberKickMessage = MemberKickMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            UUID playerId = UUID.fromString(memberKickMessage.getPlayerId());
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.groupKickService.leaderKickMember(player, memberKickMessage.getLeaderName(), memberKickMessage.getGroupMemberName());
        }).execute();
    }
}

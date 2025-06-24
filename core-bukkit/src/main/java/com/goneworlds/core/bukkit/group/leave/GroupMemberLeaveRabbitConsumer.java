package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.MemberLeaveMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupMemberLeaveRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final GroupLeaveService groupLeaveService;

    @Inject
    public GroupMemberLeaveRabbitConsumer(TaskService taskService,
                                          PlayerAdapter playerAdapter,
                                          GroupLeaveService groupLeaveService) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.groupLeaveService = groupLeaveService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MemberLeaveMessage memberLeaveMessage;
        try {
            memberLeaveMessage = MemberLeaveMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
        UUID playerId = UUID.fromString(memberLeaveMessage.getPlayerId());
        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.groupLeaveService.groupMemberLeave(player, memberLeaveMessage.getGroupMemberName());
        }).execute();
    }
}

package com.goneworlds.core.bukkit.group.join;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.MemberJoinMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupMemberJoinRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final GroupJoinService groupJoinService;

    @Inject
    public GroupMemberJoinRabbitConsumer(TaskService taskService,
                                         PlayerAdapter playerAdapter,
                                         GroupJoinService groupJoinService) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.groupJoinService = groupJoinService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MemberJoinMessage memberJoinMessage;
        try {
            memberJoinMessage = MemberJoinMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
        UUID playerId = UUID.fromString(memberJoinMessage.getPlayerId());
        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.groupJoinService.join(player, memberJoinMessage.getGroupMemberName());
        }).execute();
    }
}

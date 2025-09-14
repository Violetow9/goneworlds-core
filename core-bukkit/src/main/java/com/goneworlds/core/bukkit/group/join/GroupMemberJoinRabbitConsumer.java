package com.goneworlds.core.bukkit.group.join;

import com.goneworlds.core.bukkit.group.GroupMember;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.MemberJoin;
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
        MemberJoin memberJoin;
        try {
            memberJoin = MemberJoin.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(memberJoin.getPlayerId());
        GroupMember member = new GroupMember(
                UUID.fromString(memberJoin.getMember().getId()),
                memberJoin.getMember().getName()
        );

        this.taskService
                .newSyncTask(() -> this.groupJoinService.groupMemberJoin(playerId, member))
                .execute();
    }
}

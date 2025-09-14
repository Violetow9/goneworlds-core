package com.goneworlds.core.bukkit.group.join;

import com.goneworlds.core.bukkit.group.Group;
import com.goneworlds.core.bukkit.group.GroupMember;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.PlayerJoinGroup;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class PlayerJoinGroupRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final GroupJoinService groupJoinService;

    @Inject
    public PlayerJoinGroupRabbitConsumer(
            TaskService taskService,
            GroupJoinService groupJoinService
    ) {
        this.taskService = taskService;
        this.groupJoinService = groupJoinService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        PlayerJoinGroup playerJoinGroup;
        try {
            playerJoinGroup = PlayerJoinGroup.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(playerJoinGroup.getPlayerId());

        Map<UUID, GroupMember> members = new HashMap<>();

        PlayerJoinGroup.Group protoGroup = playerJoinGroup.getGroup();
        for (PlayerJoinGroup.Group.Member protoMember : protoGroup.getMembersList()) {
            UUID memberId = UUID.fromString(protoMember.getId());
            GroupMember member = new GroupMember(
                    memberId,
                    protoMember.getName()
            );
            members.put(memberId, member);
        }

        Group group = new Group(
                members.get(UUID.fromString(protoGroup.getLeaderId())),
                members
        );

        this.taskService.newSyncTask(() -> this.groupJoinService.playerJoin(playerId, group)).execute();
    }
}

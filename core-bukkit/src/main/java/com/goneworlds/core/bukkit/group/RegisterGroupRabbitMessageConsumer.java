package com.goneworlds.core.bukkit.group;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.RegisterGroupMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Created by Violetow9 on 12/09/2025
 */

public class RegisterGroupRabbitMessageConsumer implements RabbitMessageConsumer {
    private final GroupRepository groupRepository;

    @Inject
    public RegisterGroupRabbitMessageConsumer(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        RegisterGroupMessage registerGroupMessage;
        try {
            registerGroupMessage = RegisterGroupMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
        UUID playerId = UUID.fromString(registerGroupMessage.getPlayerId());
        UUID leaderId = UUID.fromString(registerGroupMessage.getGroup().getLeaderId());
        Map<UUID, GroupMember> members = registerGroupMessage.getGroup().getMembersList().stream()
                .collect(Collectors.toMap(
                                member -> UUID.fromString(member.getId()),
                                member -> new GroupMember(
                                        UUID.fromString(member.getId()),
                                        member.getName()
                                )
                        )
                );
        Group group = new Group(
                members.get(leaderId),
                members
        );
        this.groupRepository.save(playerId, group);
    }
}

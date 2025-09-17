package com.goneworlds.core.bukkit.friend.add;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.friend.Received;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class FriendAddRequestRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final FriendAddService friendAddService;

    @Inject
    public FriendAddRequestRabbitConsumer(
            TaskService taskService,
            FriendAddService friendAddService
    ) {
        this.taskService = taskService;
        this.friendAddService = friendAddService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        Received received;
        try {
            received = Received.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to parse Received from message body", e);
        }

        UUID inviteeId = UUID.fromString(received.getInviteeId());
        String inviterName = received.getInviterName();

        this.taskService.newSyncTask(() -> this.friendAddService.receiveFriendRequest(
                inviteeId,
                inviterName
        )).execute();
    }
}

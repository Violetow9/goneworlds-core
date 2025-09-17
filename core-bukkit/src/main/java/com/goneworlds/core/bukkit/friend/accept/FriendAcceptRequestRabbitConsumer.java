package com.goneworlds.core.bukkit.friend.accept;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.friend.AcceptedRequest;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class FriendAcceptRequestRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final FriendAcceptService friendAcceptService;

    @Inject
    public FriendAcceptRequestRabbitConsumer(
            TaskService taskService,
            FriendAcceptService friendAcceptService
    ) {
        this.taskService = taskService;
        this.friendAcceptService = friendAcceptService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        AcceptedRequest request;
        try {
            request = AcceptedRequest.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to parse AcceptedRequest from message body", e);
        }

        UUID inviteeId = UUID.fromString(request.getInviteeId());
        String inviterName = request.getInviterName();

        this.taskService.newSyncTask(() -> this.friendAcceptService.receiveFriendAcceptedNotification(
                inviteeId,
                inviterName
        )).execute();
    }
}

package com.goneworlds.core.bukkit.friend.decline;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.astraeus.player.friend.DeclineRequest;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class FriendDeclineRequestRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final FriendDeclineService friendDeclineService;

    @Inject
    public FriendDeclineRequestRabbitConsumer(
            TaskService taskService,
            FriendDeclineService friendDeclineService
    ) {
        this.taskService = taskService;
        this.friendDeclineService = friendDeclineService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        DeclineRequest declineRequest;
        try {
            declineRequest = DeclineRequest.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to parse DeclineRequest from message body", e);
        }

        UUID playerId = UUID.fromString(declineRequest.getPlayerId());
        String targetName = declineRequest.getTargetName();

        this.taskService.newSyncTask(() -> this.friendDeclineService.friendDeclined(
                playerId,
                targetName
        )).execute();
    }
}

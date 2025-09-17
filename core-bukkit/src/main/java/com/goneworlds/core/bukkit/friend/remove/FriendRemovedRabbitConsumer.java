package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.friend.Removed;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class FriendRemovedRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final FriendRemoveService friendRemoveService;

    @Inject
    public FriendRemovedRabbitConsumer(
            TaskService taskService,
            FriendRemoveService friendRemoveService
    ) {
        this.taskService = taskService;
        this.friendRemoveService = friendRemoveService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        Removed removed;
        try {
            removed = Removed.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to parse Removed from message body", e);
        }

        UUID playerId = UUID.fromString(removed.getPlayerId());
        String removerName = removed.getRemoverName();

        this.taskService.newSyncTask(() -> this.friendRemoveService.friendRemoved(
                playerId,
                removerName
        )).execute();
    }
}

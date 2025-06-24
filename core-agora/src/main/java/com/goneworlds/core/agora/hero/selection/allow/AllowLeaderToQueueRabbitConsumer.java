package com.goneworlds.core.agora.hero.selection.allow;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.matchmaking.AllowLeaderToQueueMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/9/25
 */

public class AllowLeaderToQueueRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final AllowLeaderToQueueService allowLeaderToQueueService;

    @Inject
    public AllowLeaderToQueueRabbitConsumer(TaskService taskService,
                                            PlayerAdapter playerAdapter,
                                            AllowLeaderToQueueService allowLeaderToQueueService) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.allowLeaderToQueueService = allowLeaderToQueueService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        AllowLeaderToQueueMessage allowLeaderToQueueMessage;
        try {
            allowLeaderToQueueMessage = AllowLeaderToQueueMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            UUID playerId = UUID.fromString(allowLeaderToQueueMessage.getPlayerId());
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.allowLeaderToQueueService.allowLeaderToQueue(player);
        }).execute();
    }
}

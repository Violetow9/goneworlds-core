package com.goneworlds.core.agora.queue.join;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.matchmaking.queue.LeaderJoinMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/9/25
 */

public class QueueEntryLeaderJoinRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final QueueJoinService queueJoinService;

    @Inject
    public QueueEntryLeaderJoinRabbitConsumer(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            QueueJoinService queueJoinService
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.queueJoinService = queueJoinService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        LeaderJoinMessage leaderJoinMessage;
        try {
            leaderJoinMessage = LeaderJoinMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            UUID playerId = UUID.fromString(leaderJoinMessage.getPlayerId());
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.queueJoinService.groupLeaderJoinQueue(player, leaderJoinMessage.getLeaderName());
        }).execute();
    }
}

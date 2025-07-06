package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.LeaderJoinMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class QueueEntryLeaderJoinRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final HeroSelectionJoinService heroSelectionJoinService;
    private final HeroSelectionLeaderJoinMapper heroSelectionLeaderJoinMapper;

    @Inject
    public QueueEntryLeaderJoinRabbitConsumer(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            HeroSelectionJoinService heroSelectionJoinService,
            HeroSelectionLeaderJoinMapper heroSelectionLeaderJoinMapper
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.heroSelectionJoinService = heroSelectionJoinService;
        this.heroSelectionLeaderJoinMapper = heroSelectionLeaderJoinMapper;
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
            HeroSelection heroSelection = this.heroSelectionLeaderJoinMapper.fromProto(leaderJoinMessage);
            this.heroSelectionJoinService.leaderJoinHeroSelection(player, heroSelection);
        }).execute();
    }
}

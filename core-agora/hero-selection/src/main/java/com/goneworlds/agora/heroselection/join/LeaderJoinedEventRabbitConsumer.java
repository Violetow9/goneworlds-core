package com.goneworlds.agora.heroselection.join;

import com.goneworlds.agora.heroselection.HeroSelection;
import com.goneworlds.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.HeroSelectionLeaderJoinedEvent;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class LeaderJoinedEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final PlayerAdapter playerAdapter;
    private final LeaderJoinMapper leaderJoinMapper;

    @Inject
    public LeaderJoinedEventRabbitConsumer(
            TaskService taskService,
            PluginManager pluginManager,
            PlayerAdapter playerAdapter,
            LeaderJoinMapper leaderJoinMapper
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
        this.playerAdapter = playerAdapter;
        this.leaderJoinMapper = leaderJoinMapper;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        HeroSelectionLeaderJoinedEvent event;
        try {
            event = HeroSelectionLeaderJoinedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(event.getPlayerId());
        HeroSelectionQueueEntry queueEntry =

        HeroSelectionLeaderJoinedEvent.QueueEntry queueEntry = event.getQueueEntry();

        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            HeroSelection heroSelection = this.leaderJoinMapper.fromProto(leaderJoinMessage);
            this.pluginManager.callEvent(new LeaderJoinEvent(player, heroSelection));
        }).execute();
    }
}

package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.LeaderJoinMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionJoinedEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final PlayerAdapter playerAdapter;
    private final HeroSelectionLeaderJoinMapper heroSelectionLeaderJoinMapper;

    @Inject
    public HeroSelectionJoinedEventRabbitConsumer(
            TaskService taskService,
            PluginManager pluginManager,
            PlayerAdapter playerAdapter,
            HeroSelectionLeaderJoinMapper heroSelectionLeaderJoinMapper
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
        this.playerAdapter = playerAdapter;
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

        UUID playerId = UUID.fromString(leaderJoinMessage.getPlayerId());

        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            HeroSelection heroSelection = this.heroSelectionLeaderJoinMapper.fromProto(leaderJoinMessage);
            this.pluginManager.callEvent(new HeroSelectionJoinEvent(player, heroSelection));
        }).execute();
    }
}

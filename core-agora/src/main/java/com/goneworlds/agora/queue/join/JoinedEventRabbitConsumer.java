package com.goneworlds.agora.queue.join;

import com.goneworlds.agora.queue.QueueEntry;
import com.goneworlds.agora.queue.QueueEntryMapper;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.queue.QueueJoinedEvent;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/9/25
 */

@Singleton
public class JoinedEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final PlayerAdapter playerAdapter;
    private final QueueEntryMapper queueEntryMapper;

    @Inject
    public JoinedEventRabbitConsumer(
            TaskService taskService,
            PluginManager pluginManager,
            PlayerAdapter playerAdapter,
            QueueEntryMapper queueEntryMapper
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
        this.playerAdapter = playerAdapter;
        this.queueEntryMapper = queueEntryMapper;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        QueueJoinedEvent event;
        try {
            event = QueueJoinedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(event.getPlayerId());
        QueueEntry entry = this.queueEntryMapper.fromProto(event.getEntry());

        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.pluginManager.callEvent(new JoinEvent(player, entry));
        }).execute();
    }
}

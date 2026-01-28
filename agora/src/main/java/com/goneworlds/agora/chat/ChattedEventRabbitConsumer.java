package com.goneworlds.agora.chat;

import com.goneworlds.core.bukkit.chat.Chat;
import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerProfileMapper;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.chat.ChattedEvent;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/01/2025
 */

@Singleton
public class ChattedEventRabbitConsumer implements RabbitMessageConsumer {
    private final PluginManager pluginManager;
    private final TaskService taskService;
    private final PlayerProfileMapper playerProfileMapper;

    @Inject
    public ChattedEventRabbitConsumer(
            PluginManager pluginManager,
            TaskService taskService,
            PlayerProfileMapper playerProfileMapper
    ) {
        this.pluginManager = pluginManager;
        this.taskService = taskService;
        this.playerProfileMapper = playerProfileMapper;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        ChattedEvent event;
        try {
            event = ChattedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        PlayerProfile profile = this.playerProfileMapper.fromProto(
                event.getChat().getProfile()
        );

        Chat chat = new Chat(
                event.getLobbyId(),
                profile,
                event.getChat().getContent()
        );

        this.taskService.newSyncTask(() -> this.pluginManager.callEvent(
                new AgoraChatEvent(chat)
        )).execute();
    }
}

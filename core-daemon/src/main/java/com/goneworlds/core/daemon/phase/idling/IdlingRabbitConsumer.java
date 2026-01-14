package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamMapper;
import com.goneworlds.proto.game.CreationMessage;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 01/12/2024
 */

@Singleton
public class IdlingRabbitConsumer implements RabbitMessageConsumer {
    private final PluginManager pluginManager;
    private final TaskService taskService;
    private final TeamMapper teamMapper;

    @Inject
    public IdlingRabbitConsumer(
            PluginManager pluginManager,
            TaskService taskService,
            TeamMapper teamMapper
    ) {
        this.pluginManager = pluginManager;
        this.taskService = taskService;
        this.teamMapper = teamMapper;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        CreationMessage creationMessage;
        try {
            creationMessage = CreationMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            List<Team> teams = creationMessage.getTeamsList()
                    .stream()
                    .map(this.teamMapper::fromCreation)
                    .toList();
            this.pluginManager.callEvent(new GameCreationEvent(teams));
        }).execute();
    }
}

package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.core.daemon.phase.Phase;
import com.goneworlds.core.daemon.phase.PhaseService;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamMapper;
import com.goneworlds.core.daemon.team.TeamRepository;
import com.goneworlds.proto.astraeus.game.GameCreationFailedMessage;
import com.goneworlds.proto.game.CreationMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Created by Violetow9 on 01/12/2024
 */

public class IdlingRabbitConsumer implements RabbitMessageConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(IdlingRabbitConsumer.class);

    private final TaskService taskService;
    private final AstraeusRabbitPublisher rabbitPublisher;
    private final PhaseService phaseService;
    private final TeamMapper teamMapper;
    private final TeamRepository teamRepository;

    @Inject
    public IdlingRabbitConsumer(
            TaskService taskService,
            AstraeusRabbitPublisher rabbitPublisher,
            PhaseService phaseService,
            TeamMapper teamMapper,
            TeamRepository teamRepository
    ) {
        this.taskService = taskService;
        this.rabbitPublisher = rabbitPublisher;
        this.phaseService = phaseService;
        this.teamMapper = teamMapper;
        this.teamRepository = teamRepository;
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
            try {
                List<Team> teams = creationMessage.getTeamsList()
                        .stream()
                        .map(this.teamMapper::fromCreation)
                        .toList();
                LOGGER.info("Creating teams: {}", teams);
                this.teamRepository.saveAll(teams);
                this.phaseService.changePhase(Phase.WAITING);
            } catch (Exception e) {
                LOGGER.error("Failed to create game from message: {}", creationMessage, e);
                GameCreationFailedMessage gameCreationFailedMessage = GameCreationFailedMessage.newBuilder().build();
                this.rabbitPublisher.publishMessage(
                        "",
                        "game_creation_failed",
                        gameCreationFailedMessage.toByteArray()
                );
            }
        }).execute();
    }
}

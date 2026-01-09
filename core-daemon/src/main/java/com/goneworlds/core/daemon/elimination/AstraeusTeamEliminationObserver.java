package com.goneworlds.core.daemon.elimination;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.goneworlds.proto.astraeus.game.TeamEliminationMessage;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 31/01/2025
 */

@Singleton
public class AstraeusTeamEliminationObserver implements EliminationObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(AstraeusTeamEliminationObserver.class);

    private final TeamService teamService;
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusTeamEliminationObserver(
            TeamService teamService,
            AstraeusRabbitPublisher rabbitPublisher
    ) {
        this.teamService = teamService;
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public void onElimination(@NotNull Elimination elimination) {
        Team team = this.teamService.findTeamByPlayerId(elimination.player().id()).orElse(null);
        if (team == null) {
            LOGGER.warn("Team not found for player id {}", elimination.player().id());
            return;
        }
        int alivePlayerCount = team.players().alive().count();
        if (alivePlayerCount > 0) {
            return;
        }

        TeamEliminationMessage teamEliminationMessage = TeamEliminationMessage.newBuilder()
                .setTeamId(team.id())
                .build();
        this.rabbitPublisher.publishMessage(
                "",
                "team_eliminated",
                teamEliminationMessage.toByteArray()
        );
    }
}

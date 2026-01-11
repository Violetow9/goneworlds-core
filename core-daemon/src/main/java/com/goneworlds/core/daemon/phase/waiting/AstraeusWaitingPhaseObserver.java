package com.goneworlds.core.daemon.phase.waiting;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.core.common.server.ServerId;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.team.TeamService;
import com.goneworlds.proto.astraeus.game.SendPlayersToGameServerMessage;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

/**
 * Created by Violetow9 on 5/27/25
 */

@Singleton
public class AstraeusWaitingPhaseObserver implements PhaseObserver {
    private final String serverId;
    private final AstraeusRabbitPublisher rabbitPublisher;
    private final TeamService teamService;

    @Inject
    public AstraeusWaitingPhaseObserver(
            @ServerId String serverId,
            AstraeusRabbitPublisher rabbitPublisher,
            TeamService teamService
    ) {
        this.serverId = serverId;
        this.rabbitPublisher = rabbitPublisher;
        this.teamService = teamService;
    }

    @Override
    public void onStart() {
        List<String> playerIds = this.teamService.getTeams().toList().stream()
                .flatMap(team -> team.players().toList().stream()
                        .map(gamePlayer -> gamePlayer.id().toString()))
                .toList();

        SendPlayersToGameServerMessage sendPlayersToGameServerMessage = SendPlayersToGameServerMessage.newBuilder()
                .setServerId(this.serverId)
                .addAllPlayerIds(playerIds)
                .build();
        this.rabbitPublisher.publishMessage(
                "",
                "send_players_to_game_server",
                sendPlayersToGameServerMessage.toByteArray()
        );
    }

    @Override
    public void onEnd() {

    }
}

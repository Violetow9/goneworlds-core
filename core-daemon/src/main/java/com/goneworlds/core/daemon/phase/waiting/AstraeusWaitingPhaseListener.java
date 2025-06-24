package com.goneworlds.core.daemon.phase.waiting;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.core.common.server.ServerId;
import com.goneworlds.core.daemon.phase.PhaseStartEvent;
import com.goneworlds.core.daemon.team.TeamService;
import com.goneworlds.proto.astraeus.game.SendPlayersToGameServerMessage;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.List;

/**
 * Created by Violetow9 on 5/27/25
 */

public class AstraeusWaitingPhaseListener implements Listener {
    private final String serverId;
    private final AstraeusRabbitPublisher rabbitPublisher;
    private final TeamService teamService;

    @Inject
    public AstraeusWaitingPhaseListener(
            @ServerId String serverId,
            AstraeusRabbitPublisher rabbitPublisher,
            TeamService teamService
    ) {
        this.serverId = serverId;
        this.rabbitPublisher = rabbitPublisher;
        this.teamService = teamService;
    }

    @EventHandler
    public void onStart(PhaseStartEvent event) {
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
}

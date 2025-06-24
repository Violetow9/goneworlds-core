package com.goneworlds.core.daemon.phase.ending;

import com.goneworlds.core.bukkit.scheduler.CountdownTask;
import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.core.daemon.phase.Phase;
import com.goneworlds.core.daemon.phase.PhaseService;
import com.goneworlds.proto.astraeus.game.SendPlayersToLobbyServerMessage;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 13/01/2025
 */

public class SendToHubEndingCountdownTask implements CountdownTask {
    private final Plugin plugin;
    private final AstraeusRabbitPublisher rabbitPublisher;
    private final PhaseService phaseService;

    @Inject
    public SendToHubEndingCountdownTask(
            Plugin plugin,
            AstraeusRabbitPublisher rabbitPublisher,
            PhaseService phaseService
    ) {
        this.plugin = plugin;
        this.rabbitPublisher = rabbitPublisher;
        this.phaseService = phaseService;
    }

    @Override
    public void onTick(int tick) {
        this.plugin.getServer().sendActionBar(
                Component.text("Teleportation to the lobby in", NamedTextColor.WHITE)
                        .appendSpace()
                        .append(Component.text(tick, NamedTextColor.RED))
                        .appendSpace()
                        .append(Component.text("seconds", NamedTextColor.YELLOW))
        );
    }

    @Override
    public void complete() {
        SendPlayersToLobbyServerMessage sendPlayersToLobbyServerMessage = SendPlayersToLobbyServerMessage
                .newBuilder()
                .addAllPlayerIds(this.plugin.getServer().getOnlinePlayers()
                        .stream()
                        .map(player -> player.getUniqueId().toString())
                        .toList())
                .build();
        this.rabbitPublisher.publishMessage(
                "",
                "send_players_to_lobby_server",
                sendPlayersToLobbyServerMessage.toByteArray()
        );
        this.phaseService.changePhase(Phase.TERMINATED);
    }
}

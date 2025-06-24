package com.goneworlds.core.daemon.phase.waiting.player;

import com.goneworlds.core.bukkit.scheduler.CountdownTask;
import com.goneworlds.core.daemon.cancel.CancelReason;
import com.goneworlds.core.daemon.cancel.CancelService;
import com.goneworlds.core.daemon.phase.Phase;
import com.goneworlds.core.daemon.phase.PhaseService;
import com.goneworlds.core.daemon.phase.waiting.WaitingConfig;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 1/20/25
 */

public class WaitingPlayerCheckTask implements CountdownTask {
    private static final Logger LOGGER = LoggerFactory.getLogger(WaitingPlayerCheckTask.class);

    private final Plugin plugin;
    private final CancelService cancelService;
    private final PhaseService phaseService;
    private final TeamService teamService;
    private final WaitingConfig waitingConfig;

    @Inject
    public WaitingPlayerCheckTask(
            Plugin plugin,
            CancelService cancelService,
            PhaseService phaseService,
            TeamService teamService,
            WaitingConfig waitingConfig
    ) {
        this.plugin = plugin;
        this.cancelService = cancelService;
        this.phaseService = phaseService;
        this.teamService = teamService;
        this.waitingConfig = waitingConfig;
    }

    @Override
    public void onTick(int tick) {
        int onlinePlayers = this.teamService.getTeams().toList().stream()
                .mapToInt(team -> team.players().online().count())
                .sum();

        int totalPlayers = this.teamService.getTeams().toList().stream()
                .mapToInt(team -> team.players().count())
                .sum();

        int missingPlayers = totalPlayers - onlinePlayers;

        LOGGER.info("Online players: {}/{}, {} missing", onlinePlayers, totalPlayers, missingPlayers);

        if (missingPlayers == 0) {
            this.phaseService.changePhase(Phase.STARTING);
            return;
        }

        this.plugin.getServer().sendActionBar(
                Component.text("Waiting for", NamedTextColor.WHITE)
                        .append(Component.space())
                        .append(Component.text(missingPlayers, NamedTextColor.GREEN))
                        .append(Component.space())
                        .append(Component.text("more players to join", NamedTextColor.WHITE))
        );
    }

    @Override
    public void complete() {
        int onlinePlayers = this.teamService.getTeams().toList().stream()
                .mapToInt(team -> team.players().online().count())
                .sum();

        int totalPlayers = this.teamService.getTeams().toList().stream()
                .mapToInt(team -> team.players().count())
                .sum();

        int onlinePercentage = onlinePlayers * 100 / totalPlayers;
        LOGGER.info("Online players: {}/{}, {}% online", onlinePlayers, totalPlayers, onlinePercentage);

        if (onlinePercentage < this.waitingConfig.minPlayerPercentageToStart()) {
            this.cancelService.cancelGame(CancelReason.NOT_ENOUGH_PLAYERS);
            return;
        }

        this.plugin.getServer().sendActionBar(
                Component.text("Game starting with", NamedTextColor.WHITE)
                        .append(Component.space())
                        .append(Component.text(onlinePercentage, NamedTextColor.GREEN))
                        .append(Component.space())
                        .append(Component.text("players", NamedTextColor.WHITE))
        );

        this.phaseService.changePhase(Phase.STARTING);
    }
}

package com.goneworlds.core.daemon.combatlogger;

import com.goneworlds.core.daemon.dropout.DropOut;
import com.goneworlds.core.daemon.elimination.*;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.goneworlds.core.daemon.world.WorldPosition;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

@Singleton
public class EliminationCombatLoggerExpireHandler implements CombatLoggerExpireHandler {
    private final Plugin plugin;
    private final EliminationService eliminationService;
    private final TeamService teamService;

    @Inject
    public EliminationCombatLoggerExpireHandler(
            Plugin plugin,
            EliminationService eliminationService,
            TeamService teamService
    ) {
        this.plugin = plugin;
        this.eliminationService = eliminationService;
        this.teamService = teamService;
    }

    @Override
    public void handleExpiration(@NotNull CombatLogger combatLogger) {
        Team team = this.teamService.findTeamByPlayerId(combatLogger.player().id()).orElseThrow();
        this.eliminationService.eliminate(new Elimination(
                combatLogger.player(),
                team,
                EliminationReason.DISCONNECT,
                new DropOut(
                        WorldPosition.fromLocation(combatLogger.entity().getLocation()),
                        CombatLoggerUtils.getDropContents(combatLogger)
                ),
                new MessageEliminationExecutor(
                        this.plugin,
                        combatLogger.player(),
                        new DisconnectEliminationMessageBuilder()
                )
        ));
    }
}

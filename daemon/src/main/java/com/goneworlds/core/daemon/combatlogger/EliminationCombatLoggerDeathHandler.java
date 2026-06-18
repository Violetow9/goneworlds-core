package com.goneworlds.core.daemon.combatlogger;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.dropout.DropOut;
import com.goneworlds.core.daemon.elimination.*;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.goneworlds.core.daemon.world.WorldPosition;
import com.google.inject.Inject;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class EliminationCombatLoggerDeathHandler implements CombatLoggerDeathHandler {
    private final Plugin plugin;
    private final PlayerAdapter playerAdapter;
    private final EliminationService eliminationService;
    private final TeamService teamService;

    @Inject
    public EliminationCombatLoggerDeathHandler(
            Plugin plugin,
            PlayerAdapter playerAdapter,
            EliminationService eliminationService,
            TeamService teamService
    ) {
        this.plugin = plugin;
        this.playerAdapter = playerAdapter;
        this.eliminationService = eliminationService;
        this.teamService = teamService;
    }

    @Override
    public void handleEnvironmentDeath(@NotNull CombatLogger combatLogger) {
        Team team = this.teamService.findTeamByPlayerId(combatLogger.player().id()).orElseThrow();
        this.eliminationService.eliminate(new Elimination(
                combatLogger.player(),
                team,
                EliminationReason.ENVIRONMENT,
                new DropOut(
                        WorldPosition.fromLocation(combatLogger.entity().getLocation()),
                        CombatLoggerUtils.getDropContents(combatLogger)
                ),
                new MessageEliminationExecutor(
                        this.plugin,
                        combatLogger.player(),
                        new EnvironmentEliminationMessageBuilder()
                )
        ));
    }

    @Override
    public void handleKilledByPlayerDeath(@NotNull CombatLogger combatLogger, @NotNull GamePlayer killer) {
        Team team = this.teamService.findTeamByPlayerId(combatLogger.player().id()).orElseThrow();
        this.eliminationService.eliminate(new Elimination(
                combatLogger.player(),
                team,
                EliminationReason.PLAYER,
                new DropOut(
                        WorldPosition.fromLocation(combatLogger.entity().getLocation()),
                        CombatLoggerUtils.getDropContents(combatLogger)
                ),
                new CompositeEliminationExecutor(List.of(
                        new MessageEliminationExecutor(
                                this.plugin,
                                combatLogger.player(),
                                new KillEliminationMessageBuilder(killer)
                        ),
                        new KillerKillEliminationExecutor(
                                this.playerAdapter,
                                combatLogger.player(),
                                killer
                        ),
                        new VictimKillEliminationExecutor(
                                this.playerAdapter,
                                combatLogger.player(),
                                killer
                        )
                ))
        ));
    }
}

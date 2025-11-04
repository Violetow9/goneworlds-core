package com.goneworlds.core.daemon.phase.running.combatlogger;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.phase.running.dropout.DropOut;
import com.goneworlds.core.daemon.phase.running.elimination.*;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.world.WorldPosition;
import com.google.inject.Inject;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 3/19/25
 */

public class EliminationCombatLoggerDeathHandler implements CombatLoggerDeathHandler {
    private final Plugin plugin;
    private final PlayerAdapter playerAdapter;
    private final EliminationService eliminationService;

    @Inject
    public EliminationCombatLoggerDeathHandler(
            Plugin plugin,
            PlayerAdapter playerAdapter,
            EliminationService eliminationService
    ) {
        this.plugin = plugin;
        this.playerAdapter = playerAdapter;
        this.eliminationService = eliminationService;
    }

    @Override
    public void handleEnvironmentDeath(@NotNull CombatLogger combatLogger) {
        this.eliminationService.eliminate(new Elimination(
                combatLogger.player(),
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
        this.eliminationService.eliminate(new Elimination(
                combatLogger.player(),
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

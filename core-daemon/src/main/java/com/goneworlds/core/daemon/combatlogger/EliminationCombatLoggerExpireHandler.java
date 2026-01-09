package com.goneworlds.core.daemon.combatlogger;

import com.goneworlds.core.daemon.dropout.DropOut;
import com.goneworlds.core.daemon.elimination.*;
import com.goneworlds.core.daemon.world.WorldPosition;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/19/25
 */

@Singleton
public class EliminationCombatLoggerExpireHandler implements CombatLoggerExpireHandler {
    private final Plugin plugin;
    private final EliminationService eliminationService;

    @Inject
    public EliminationCombatLoggerExpireHandler(
            Plugin plugin,
            EliminationService eliminationService
    ) {
        this.plugin = plugin;
        this.eliminationService = eliminationService;
    }

    @Override
    public void handleExpiration(@NotNull CombatLogger combatLogger) {
        this.eliminationService.eliminate(new Elimination(
                combatLogger.player(),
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

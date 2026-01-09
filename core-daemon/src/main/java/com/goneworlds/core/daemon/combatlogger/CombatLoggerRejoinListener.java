package com.goneworlds.core.daemon.combatlogger;

import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scoreboard.Scoreboard;

/**
 * Created by Violetow9 on 1/29/25
 */

@Singleton
public class CombatLoggerRejoinListener implements Listener {
    private final GamePlayerService gamePlayerService;
    private final EliminatedService eliminatedService;
    private final CombatLoggerRepository combatLoggerRepository;
    private final CombatLoggerService combatLoggerService;
    private final Scoreboard scoreboard;

    @Inject
    public CombatLoggerRejoinListener(
            GamePlayerService gamePlayerService,
            EliminatedService eliminatedService,
            CombatLoggerRepository combatLoggerRepository,
            CombatLoggerService combatLoggerService,
            Scoreboard scoreboard
    ) {
        this.gamePlayerService = gamePlayerService;
        this.eliminatedService = eliminatedService;
        this.combatLoggerRepository = combatLoggerRepository;
        this.combatLoggerService = combatLoggerService;
        this.scoreboard = scoreboard;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        GamePlayer gamePlayer = this.gamePlayerService
                .getById(player.getUniqueId())
                .orElse(null);
        if (gamePlayer == null) {
            return;
        }

        if (this.eliminatedService.isEliminated(gamePlayer.id())) {
            return;
        }

        CombatLogger combatLogger = this.combatLoggerRepository
                .getByPlayerId(player.getUniqueId())
                .orElse(null);
        if (combatLogger == null) {
            return;
        }

        this.combatLoggerService.removeCombatLogger(
                new PlayerCombatLoggerRestorer(player, this.scoreboard),
                combatLogger
        );
    }
}

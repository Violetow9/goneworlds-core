package com.goneworlds.core.daemon.combatlogger;

import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * Created by Violetow9 on 1/29/25
 */

@Singleton
public class CombatLoggerDisconnectListener implements Listener {
    private final GamePlayerService gamePlayerService;
    private final EliminatedService eliminatedService;
    private final CombatLoggerService combatLoggerService;

    @Inject
    public CombatLoggerDisconnectListener(
            GamePlayerService gamePlayerService,
            EliminatedService eliminatedService,
            CombatLoggerService combatLoggerService
    ) {
        this.gamePlayerService = gamePlayerService;
        this.eliminatedService = eliminatedService;
        this.combatLoggerService = combatLoggerService;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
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

        CombatLoggerSource combatLoggerSource = new PlayerCombatLoggerSource(
                player,
                gamePlayer
        );
        this.combatLoggerService.createCombatLogger(combatLoggerSource, gamePlayer);
    }
}

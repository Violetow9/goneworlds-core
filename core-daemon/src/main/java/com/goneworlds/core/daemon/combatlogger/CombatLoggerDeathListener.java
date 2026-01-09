package com.goneworlds.core.daemon.combatlogger;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 on 1/29/25
 */

@Singleton
public class CombatLoggerDeathListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(CombatLoggerDeathListener.class);

    private final GamePlayerService gamePlayerService;
    private final CombatLoggerRepository combatLoggerRepository;
    private final Set<CombatLoggerDeathHandler> combatLoggerDeathHandlers;

    @Inject
    public CombatLoggerDeathListener(
            GamePlayerService gamePlayerService,
            CombatLoggerRepository combatLoggerRepository,
            Set<CombatLoggerDeathHandler> combatLoggerDeathHandlers
    ) {
        this.gamePlayerService = gamePlayerService;
        this.combatLoggerRepository = combatLoggerRepository;
        this.combatLoggerDeathHandlers = combatLoggerDeathHandlers;
    }

    @EventHandler
    public void onDeath(EntityDeathEvent event) {
        UUID victimId = event.getEntity().getUniqueId();
        CombatLogger combatLogger = this.combatLoggerRepository.getByNpcId(victimId).orElse(null);
        if (combatLogger == null) {
            return;
        }

        GamePlayer victimGamePlayer = this.gamePlayerService.getById(combatLogger.player().id()).orElse(null);
        if (victimGamePlayer == null) {
            LOGGER.warn("Victim team player not found for player {}", combatLogger.player().id());
            return;
        }
        LOGGER.info("Combat tag death detected for player {}", victimGamePlayer.id());
        event.setCancelled(true);

        Entity causingEntity = event.getDamageSource().getCausingEntity();
        if (causingEntity == null) {
            for (CombatLoggerDeathHandler combatLoggerDeathHandler : this.combatLoggerDeathHandlers) {
                combatLoggerDeathHandler.handleEnvironmentDeath(combatLogger);
            }
            return;
        }

        if (!(causingEntity instanceof Player killer)) {
            LOGGER.warn("Killer is not a player");
            return;
        }

        UUID killerId = killer.getUniqueId();
        GamePlayer killerGamePlayer = this.gamePlayerService.getById(killerId).orElse(null);
        if (killerGamePlayer == null) {
            LOGGER.warn("Killer team player not found for player {}", killerId);
            return;
        }

        for (CombatLoggerDeathHandler combatLoggerDeathHandler : this.combatLoggerDeathHandlers) {
            combatLoggerDeathHandler.handleKilledByPlayerDeath(
                    combatLogger,
                    killerGamePlayer
            );
        }
    }
}

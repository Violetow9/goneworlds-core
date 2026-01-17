package com.goneworlds.core.daemon.mythicmobs.condition;

import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerService;
import com.goneworlds.core.daemon.spectator.SpectatorService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import io.lumine.mythic.api.adapters.AbstractEntity;
import io.lumine.mythic.api.skills.conditions.IEntityCondition;
import io.lumine.mythic.bukkit.BukkitAdapter;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class IsTargetableCondition implements IEntityCondition {
    private static final Logger LOGGER = LoggerFactory.getLogger(IsTargetableCondition.class);

    private final GamePlayerService gamePlayerService;
    private final EliminatedService eliminatedService;
    private final SpectatorService spectatorService;

    @Inject
    public IsTargetableCondition(
            GamePlayerService gamePlayerService,
            EliminatedService eliminatedService,
            SpectatorService spectatorService
    ) {
        this.gamePlayerService = gamePlayerService;
        this.eliminatedService = eliminatedService;
        this.spectatorService = spectatorService;
    }

    @Override
    public boolean check(AbstractEntity target) {
        Entity entity = BukkitAdapter.adapt(target);

        LOGGER.info("IsTargetableCondition check - Entity: {} ({})",
                entity.getName(), entity.getType());

        if (!(entity instanceof Player player)) {
            LOGGER.info("IsTargetableCondition: Not a player, returning false");
            return false;
        }

        GamePlayer gamePlayer = this.gamePlayerService.getById(player.getUniqueId()).orElse(null);
        if (gamePlayer == null) {
            LOGGER.info("IsTargetableCondition: GamePlayer not found for {}, returning false",
                    player.getName());
            return false;
        }

        if (this.eliminatedService.isEliminated(gamePlayer.id())) {
            LOGGER.info("IsTargetableCondition: {} is eliminated, returning false",
                    player.getName());
            return false;
        }

        boolean isSpectating = this.spectatorService.isSpectating(gamePlayer.id());
        if (isSpectating) {
            LOGGER.info("IsTargetableCondition: {} is spectating, returning false",
                    player.getName());
            return false;
        }

        LOGGER.info("IsTargetableCondition: {} IS targetable, returning true", player.getName());
        return true;
    }
}
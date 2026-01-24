package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.revive.menu.ReviveMenuService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ReviveEntityInteractListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveEntityInteractListener.class);

    private final ReviveEntityService reviveEntityService;
    private final ReviveMenuService reviveMenuService;
    private final EliminatedService eliminatedService;

    @Inject
    public ReviveEntityInteractListener(
            ReviveEntityService reviveEntityService,
            ReviveMenuService reviveMenuService,
            EliminatedService eliminatedService
    ) {
        this.reviveEntityService = reviveEntityService;
        this.reviveMenuService = reviveMenuService;
        this.eliminatedService = eliminatedService;
    }

    @EventHandler
    public void onPlayerInteractAtEntity(PlayerInteractAtEntityEvent event) {
        Player player = event.getPlayer();
        LOGGER.info("Player {} interacted with entity {}", player.getName(), event.getRightClicked().getUniqueId());

        ReviveEntity reviveEntity = this.reviveEntityService
                .findByEntityId(event.getRightClicked().getUniqueId())
                .orElse(null);

        if (reviveEntity == null) {
            return;
        }

        LOGGER.info("Player {} interacted with revive entity in area {}", player.getName(), reviveEntity.getArea().getCenter());

        event.setCancelled(true);

        if (this.eliminatedService.isEliminated(player.getUniqueId())) {
            return;
        }

        LOGGER.info("Opening revive menu for player {} in area {}", player.getName(), reviveEntity.getArea().getCenter());
        this.reviveMenuService.openMenu(player, reviveEntity.getArea());
    }
}

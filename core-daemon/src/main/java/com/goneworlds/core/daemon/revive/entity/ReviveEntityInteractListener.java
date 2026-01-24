package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.revive.menu.ReviveMenuService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.jetbrains.annotations.NotNull;

@Singleton
public class ReviveEntityInteractListener implements Listener {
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
    public void onPlayerInteractAtEntity(@NotNull PlayerInteractAtEntityEvent event) {
        Player player = event.getPlayer();

        ReviveEntity reviveEntity = this.reviveEntityService
                .findByEntityId(event.getRightClicked().getUniqueId())
                .orElse(null);

        if (reviveEntity == null) {
            return;
        }

        event.setCancelled(true);

        if (this.eliminatedService.isEliminated(player.getUniqueId())) {
            return;
        }

        this.reviveMenuService.openMenu(player, reviveEntity.getArea());
    }
}

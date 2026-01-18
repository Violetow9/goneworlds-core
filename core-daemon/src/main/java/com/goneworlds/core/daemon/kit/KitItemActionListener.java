package com.goneworlds.core.daemon.kit;

import com.goneworlds.core.daemon.kit.identity.KitItemIdentityService;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

@Singleton
public class KitItemActionListener implements Listener {
    private final GamePlayerService gamePlayerService;
    private final KitItemIdentityService kitItemIdentityService;

    @Inject
    public KitItemActionListener(GamePlayerService gamePlayerService, KitItemIdentityService kitItemIdentityService) {
        this.gamePlayerService = gamePlayerService;
        this.kitItemIdentityService = kitItemIdentityService;
    }

    @EventHandler(priority = EventPriority.NORMAL)
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = event.getItem();

        if (item == null) {
            return;
        }

        GamePlayer gamePlayer = this.gamePlayerService.getById(player.getUniqueId()).orElseThrow();

        KitItem kitItem = this.kitItemIdentityService.getKitItem(gamePlayer, item).orElse(null);
        if (kitItem == null) {
            return;
        }

        KitItemAction action = KitItemAction.from(event.getAction(), player.isSneaking());

        if (kitItem.actionHandler().handleAction(new KitItemActionContext(gamePlayer, action))) {
            event.setCancelled(true);
        }
    }
}

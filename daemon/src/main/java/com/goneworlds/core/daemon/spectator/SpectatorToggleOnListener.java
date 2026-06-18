package com.goneworlds.core.daemon.spectator;

import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

/**
 * Created by Violetow9 on 10/24/24
 */

@Singleton
public class SpectatorToggleOnListener implements Listener {
    private final HotbarService hotbarService;
    private final Hotbar hotbar;

    @Inject
    public SpectatorToggleOnListener(
            HotbarService hotbarService,
            @SpectatorBinding Hotbar hotbar
    ) {
        this.hotbarService = hotbarService;
        this.hotbar = hotbar;
    }

    @EventHandler
    public void onSpectatorToggleOn(SpectatorToggleOnEvent event) {
        Player player = event.getPlayer();
        player.setGameMode(GameMode.CREATIVE);
        player.setAllowFlight(true);
        player.setFlying(true);
        player.setVelocity(player.getVelocity().zero());
        player.setHealth(20);
        player.getInventory().clear();
        player.getInventory().setArmorContents(null);
        player.updateInventory();
        player.clearActiveItem();
        player.clearTitle();
        player.clearActivePotionEffects();
        player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, Integer.MAX_VALUE, false, false, false));
        this.hotbarService.giveHotbar(player, this.hotbar);
    }
}

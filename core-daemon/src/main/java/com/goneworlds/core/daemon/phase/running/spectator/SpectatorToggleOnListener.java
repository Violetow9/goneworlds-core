package com.goneworlds.core.daemon.phase.running.spectator;

import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.google.inject.Inject;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

/**
 * Created by Violetow9 on 10/24/24
 */

public class SpectatorToggleOnListener implements Listener {
    private final HotbarService hotbarService;
    private final SpectatorHotbarAdapter spectatorHotbarAdapter;

    @Inject
    public SpectatorToggleOnListener(
            HotbarService hotbarService,
            SpectatorHotbarAdapter spectatorHotbarAdapter
    ) {
        this.hotbarService = hotbarService;
        this.spectatorHotbarAdapter = spectatorHotbarAdapter;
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
        this.hotbarService.openHotbar(player, this.spectatorHotbarAdapter);
    }
}

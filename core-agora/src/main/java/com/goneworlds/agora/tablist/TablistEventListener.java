package com.goneworlds.agora.tablist;

import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerProfileRepository;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * Created by Violetow9 on 11/01/2026
 */

@Singleton
public class TablistEventListener implements Listener {
    private final PlayerProfileRepository playerProfileRepository;
    private final TablistService tablistService;

    @Inject
    public TablistEventListener(PlayerProfileRepository playerProfileRepository, TablistService tablistService) {
        this.playerProfileRepository = playerProfileRepository;
        this.tablistService = tablistService;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        PlayerProfile playerProfile = this.playerProfileRepository.getById(player.getUniqueId()).orElseThrow();
        this.tablistService.addPlayer(playerProfile);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        PlayerProfile playerProfile = this.playerProfileRepository.getById(player.getUniqueId()).orElseThrow();
        this.tablistService.removePlayer(playerProfile);
    }
}

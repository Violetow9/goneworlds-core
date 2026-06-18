package com.goneworlds.core.daemon.revive.menu;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

@Singleton
public class ReviveMenuListener implements Listener {
    private final ReviveMenuEntryRepository reviveMenuEntryRepository;

    @Inject
    public ReviveMenuListener(ReviveMenuEntryRepository reviveMenuEntryRepository) {
        this.reviveMenuEntryRepository = reviveMenuEntryRepository;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        if (this.reviveMenuEntryRepository.getEntry(player.getUniqueId()).isPresent()) {
            this.reviveMenuEntryRepository.remove(player.getUniqueId());
        }
    }
}

package com.goneworlds.core.agora.heroselection.remove;

import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 10/10/25
 */

public class RemoveListener implements Listener {
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public RemoveListener(HeroSelectionRepository heroSelectionRepository) {
        this.heroSelectionRepository = heroSelectionRepository;
    }

    @EventHandler
    public void onDelete(RemoveEvent event) {
        Player player = event.getPlayer();
        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
    }
}

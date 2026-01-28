package com.goneworlds.agora.heroselection.remove;

import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.agora.queue.join.JoinEvent;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 10/10/25
 */

@Singleton
public class RemoveListener implements Listener {
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public RemoveListener(HeroSelectionRepository heroSelectionRepository) {
        this.heroSelectionRepository = heroSelectionRepository;
    }

    @EventHandler
    public void onQueueJoin(JoinEvent event) {
        Player player = event.getPlayer();
        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
    }
}

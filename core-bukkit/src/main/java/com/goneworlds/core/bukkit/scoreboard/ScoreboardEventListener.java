package com.goneworlds.core.bukkit.scoreboard;

import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * Created by Violetow9 on 17/08/2024
 */

public class ScoreboardEventListener implements Listener {
    private final ScoreboardRepository scoreboardRepository;

    @Inject
    public ScoreboardEventListener(ScoreboardRepository scoreboardRepository) {
        this.scoreboardRepository = scoreboardRepository;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onQuit(PlayerQuitEvent event) {
        this.scoreboardRepository.delete(event.getPlayer().getUniqueId());
    }
}

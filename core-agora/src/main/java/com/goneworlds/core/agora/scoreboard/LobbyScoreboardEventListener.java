package com.goneworlds.core.agora.scoreboard;

import com.goneworlds.core.bukkit.scoreboard.ScoreboardService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class LobbyScoreboardEventListener implements Listener {
    private final ScoreboardService scoreboardService;
    private final LobbyScoreboardAdapter lobbyScoreboardAdapter;

    @Inject
    public LobbyScoreboardEventListener(ScoreboardService scoreboardService,
                                        LobbyScoreboardAdapter lobbyScoreboardAdapter) {
        this.scoreboardService = scoreboardService;
        this.lobbyScoreboardAdapter = lobbyScoreboardAdapter;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        this.scoreboardService.assignScoreboard(player, this.lobbyScoreboardAdapter);
    }
}

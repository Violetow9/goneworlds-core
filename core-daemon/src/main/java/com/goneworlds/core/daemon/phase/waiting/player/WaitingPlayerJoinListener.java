package com.goneworlds.core.daemon.phase.waiting.player;

import com.goneworlds.core.daemon.phase.waiting.WaitingBinding;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerPrepareService;
import com.goneworlds.core.daemon.player.GamePlayerPrepareStrategy;
import com.goneworlds.core.daemon.player.GamePlayerService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

/**
 * Created by Violetow9 on 12/06/2025
 */

@Singleton
public class WaitingPlayerJoinListener implements Listener {
    private final GamePlayerService gamePlayerService;
    private final GamePlayerPrepareService gamePlayerPrepareService;
    private final GamePlayerPrepareStrategy gamePlayerPrepareStrategy;

    @Inject
    public WaitingPlayerJoinListener(
            GamePlayerService gamePlayerService,
            GamePlayerPrepareService gamePlayerPrepareService,
            @WaitingBinding GamePlayerPrepareStrategy gamePlayerPrepareStrategy
    ) {
        this.gamePlayerService = gamePlayerService;
        this.gamePlayerPrepareService = gamePlayerPrepareService;
        this.gamePlayerPrepareStrategy = gamePlayerPrepareStrategy;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        GamePlayer gamePlayer = this.gamePlayerService.getById(player.getUniqueId()).orElseThrow();
        this.gamePlayerPrepareService.preparePlayer(gamePlayer, this.gamePlayerPrepareStrategy);
    }
}

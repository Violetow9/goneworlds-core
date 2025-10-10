package com.goneworlds.agora.common.global;

import com.goneworlds.core.bukkit.scoreboard.Scoreboard;
import com.goneworlds.core.bukkit.scoreboard.ScoreboardService;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class GlobalPlayerCountUpdateEventListener implements Listener {
    private final Plugin plugin;
    private final ScoreboardService scoreboardService;
    private final GlobalPlayerCounter globalPlayerCounter;

    @Inject
    public GlobalPlayerCountUpdateEventListener(
            Plugin plugin,
            ScoreboardService scoreboardService,
            GlobalPlayerCounter globalPlayerCounter
    ) {
        this.plugin = plugin;
        this.scoreboardService = scoreboardService;
        this.globalPlayerCounter = globalPlayerCounter;
    }

    @EventHandler
    public void onGlobalPlayerCountUpdate(GlobalPlayerCountUpdateEvent event) {
        this.globalPlayerCounter.update(event.getCount());

        for (Player player : this.plugin.getServer().getOnlinePlayers()) {
            Scoreboard scoreboard = this.scoreboardService
                    .findScoreboardByPlayerId(player.getUniqueId())
                    .orElse(null);
            if (scoreboard == null) {
                continue;
            }
            scoreboard.line(6, Component.text("Players:", NamedTextColor.GREEN)
                    .appendSpace()
                    .append(Component.text(this.globalPlayerCounter.count(), NamedTextColor.WHITE)));
        }
    }
}

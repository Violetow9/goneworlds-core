package com.goneworlds.agora.common.global;

import com.goneworlds.core.bukkit.scoreboard.Scoreboard;
import com.goneworlds.core.bukkit.scoreboard.ScoreboardService;
import com.google.inject.Inject;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class GlobalPlayerCountUpdateEventListener implements Listener {
    private final ScoreboardService scoreboardService;
    private final GlobalPlayerCounter globalPlayerCounter;

    @Inject
    public GlobalPlayerCountUpdateEventListener(
            ScoreboardService scoreboardService,
            GlobalPlayerCounter globalPlayerCounter
    ) {
        this.scoreboardService = scoreboardService;
        this.globalPlayerCounter = globalPlayerCounter;
    }

    @EventHandler
    public void onGlobalPlayerCountUpdate(GlobalPlayerCountUpdateEvent event) {
        this.globalPlayerCounter.update(event.getCount());

        TextComponent line = text("Players:", NamedTextColor.GREEN)
                .appendSpace()
                .append(text(
                        this.globalPlayerCounter.count(),
                        NamedTextColor.WHITE)
                );

        for (Scoreboard scoreboard : this.scoreboardService.getAllScoreboards()) {
            scoreboard.line(6, line);
        }
    }
}

package com.goneworlds.core.daemon.scoreboard;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.plugin.Plugin;
import org.bukkit.scoreboard.Criteria;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

/**
 * Created by Violetow9 on 30/01/2025
 */

public class ScoreboardModule extends AbstractModule {

    @Provides
    @Singleton
    public Scoreboard provideScoreboard(Plugin plugin) {
        Scoreboard scoreboard = plugin.getServer().getScoreboardManager().getNewScoreboard();

        Objective healthObjective = scoreboard.registerNewObjective(
                "health",
                Criteria.HEALTH,
                Component.text("❤", NamedTextColor.RED)
        );
        healthObjective.setDisplaySlot(DisplaySlot.BELOW_NAME);

        return scoreboard;
    }
}

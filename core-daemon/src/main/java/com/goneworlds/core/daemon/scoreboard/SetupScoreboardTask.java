package com.goneworlds.core.daemon.scoreboard;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.scoreboard.Criteria;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

@Singleton
public class SetupScoreboardTask implements PostLoadTask {
    private final Scoreboard scoreboard;

    @Inject
    public SetupScoreboardTask(Scoreboard scoreboard) {
        this.scoreboard = scoreboard;
    }

    @Override
    public void run() {
        Objective healthObjective = this.scoreboard.getObjective("health");
        if (healthObjective != null) {
            healthObjective.unregister();
        }

        healthObjective = this.scoreboard.registerNewObjective(
                "health",
                Criteria.HEALTH,
                Component.text("❤", NamedTextColor.RED)
        );
        healthObjective.setDisplaySlot(DisplaySlot.BELOW_NAME);
    }
}

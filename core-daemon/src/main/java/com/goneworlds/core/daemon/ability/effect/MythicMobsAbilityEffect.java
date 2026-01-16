package com.goneworlds.core.daemon.ability.effect;

import com.goneworlds.core.daemon.ability.Ability;
import com.goneworlds.core.daemon.player.GamePlayer;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MythicMobsAbilityEffect implements AbilityEffect {
    private static final Logger LOGGER = LoggerFactory.getLogger(MythicMobsAbilityEffect.class);

    private final String skillName;

    public MythicMobsAbilityEffect(@NotNull String skillName) {
        this.skillName = skillName;
    }

    @Override
    public void execute(@NotNull GamePlayer gamePlayer, @NotNull Ability ability) {
        // Execute MythicMobs skill via console command
        // Format: mm test cast <player> <skill>
        String command = String.format(
                "mm test cast %s %s",
                gamePlayer.name(),
                this.skillName
        );

        boolean success = Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);

        if (!success) {
            LOGGER.warn("Failed to dispatch MythicMobs skill command: {}", command);
        } else {
            LOGGER.debug("Executed MythicMobs skill {} for player {}", this.skillName, gamePlayer.name());
        }
    }
}

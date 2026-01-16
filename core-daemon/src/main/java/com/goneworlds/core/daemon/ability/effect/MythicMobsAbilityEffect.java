package com.goneworlds.core.daemon.ability.effect;

import com.goneworlds.core.daemon.ability.Ability;
import com.goneworlds.core.daemon.player.GamePlayer;
import io.lumine.mythic.bukkit.MythicBukkit;
import org.bukkit.entity.Player;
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
    public void execute(@NotNull Player player, @NotNull GamePlayer gamePlayer, @NotNull Ability ability) {
        try (MythicBukkit mythicBukkit = MythicBukkit.inst()) {
            mythicBukkit.getAPIHelper().castSkill(player, this.skillName);
            LOGGER.debug("Executed MythicMobs skill {} for player {}", this.skillName, gamePlayer.name());
        }
    }
}

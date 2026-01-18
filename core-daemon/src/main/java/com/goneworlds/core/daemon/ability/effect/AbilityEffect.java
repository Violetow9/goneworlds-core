package com.goneworlds.core.daemon.ability.effect;

import com.goneworlds.core.daemon.ability.Ability;
import com.goneworlds.core.daemon.player.GamePlayer;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface AbilityEffect {
    void execute(@NotNull Player player, @NotNull GamePlayer gamePlayer, @NotNull Ability ability);
}

package com.goneworlds.core.daemon.team;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 06/06/2024
 */

public record Team(
        @NotNull String id,
        @NotNull NamedTextColor color,
        @NotNull Component name,
        @NotNull TeamPlayers players
) {

    public boolean isAlive() {
        return this.players.alive().count() > 0;
    }

    public boolean isEliminated() {
        return !isAlive();
    }
}

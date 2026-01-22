package com.goneworlds.core.daemon.team;

import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Predicate;

/**
 * Created by Violetow9 on 3/3/25
 */

public interface TeamPlayers extends Iterable<GamePlayer> {
    int count();

    default boolean isEmpty() {
        return count() == 0;
    }

    boolean contains(@NotNull UUID playerId);

    @NotNull
    TeamPlayers alive();

    @NotNull
    TeamPlayers dead();

    @NotNull
    TeamPlayers online();

    @NotNull
    TeamPlayers offline();

    @NotNull
    TeamPlayers in(@NotNull Set<UUID> playerIds);

    @NotNull
    TeamPlayers except(@NotNull Set<UUID> playerIds);
    
    @NotNull
    TeamPlayers except(@NotNull UUID playerId);

    @NotNull
    TeamPlayers match(@NotNull Predicate<GamePlayer> predicate);

    @NotNull Optional<GamePlayer> player(@NotNull UUID memberId);

    @NotNull GamePlayer leader();

    @NotNull List<GamePlayer> toList();
}

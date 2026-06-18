package com.goneworlds.core.daemon.team;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Created by Violetow9 on 3/3/25
 */

@RequiredArgsConstructor
public class MapTeamPlayers implements TeamPlayers {
    private final PlayerAdapter playerAdapter;
    private final EliminatedService eliminatedService;

    private final UUID leaderId;
    private final Map<UUID, GamePlayer> players;

    @Override
    public int count() {
        return this.players.size();
    }

    @Override
    public boolean contains(@NotNull UUID playerId) {
        return this.players.containsKey(playerId);
    }

    @Override
    public @NotNull TeamPlayers alive() {
        Map<UUID, GamePlayer> filteredPlayers = this.players.entrySet().stream()
                .filter(entry ->
                        !this.eliminatedService.isEliminated(entry.getKey())
                )
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue)
                );
        return new MapTeamPlayers(
                this.playerAdapter,
                this.eliminatedService,
                this.leaderId,
                filteredPlayers
        );
    }

    @Override
    public @NotNull TeamPlayers dead() {
        Map<UUID, GamePlayer> filteredPlayers = this.players.entrySet().stream()
                .filter(entry ->
                        this.eliminatedService.isEliminated(entry.getKey())
                )
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue)
                );
        return new MapTeamPlayers(
                this.playerAdapter,
                this.eliminatedService,
                this.leaderId,
                filteredPlayers
        );
    }

    @Override
    public @NotNull TeamPlayers online() {
        Map<UUID, GamePlayer> filteredPlayers = this.players.entrySet().stream()
                .filter(entry -> {
                    Player bukkitPlayer = this.playerAdapter.fromUuid(entry.getKey()).orElse(null);
                    return bukkitPlayer != null && bukkitPlayer.isConnected();
                })
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue)
                );
        return new MapTeamPlayers(
                this.playerAdapter,
                this.eliminatedService,
                this.leaderId,
                filteredPlayers
        );
    }

    @Override
    public @NotNull TeamPlayers offline() {
        Map<UUID, GamePlayer> filteredPlayers = this.players.entrySet().stream()
                .filter(entry -> {
                    Player bukkitPlayer = this.playerAdapter.fromUuid(entry.getKey()).orElse(null);
                    return bukkitPlayer == null || !bukkitPlayer.isConnected();
                })
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue)
                );
        return new MapTeamPlayers(
                this.playerAdapter,
                this.eliminatedService,
                this.leaderId,
                filteredPlayers
        );
    }

    @Override
    public @NotNull TeamPlayers in(@NotNull Set<UUID> playerIds) {
        Map<UUID, GamePlayer> filteredPlayers = this.players.entrySet().stream()
                .filter(entry ->
                        playerIds.contains(entry.getKey())
                )
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue)
                );
        return new MapTeamPlayers(
                this.playerAdapter,
                this.eliminatedService,
                this.leaderId,
                filteredPlayers
        );
    }

    @Override
    public @NotNull TeamPlayers except(@NotNull Set<UUID> playerIds) {
        Map<UUID, GamePlayer> filteredPlayers = this.players.entrySet().stream()
                .filter(entry ->
                        !playerIds.contains(entry.getKey())
                )
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue)
                );
        return new MapTeamPlayers(
                this.playerAdapter,
                this.eliminatedService,
                this.leaderId,
                filteredPlayers
        );
    }

    @Override
    public @NotNull TeamPlayers except(@NotNull UUID playerId) {
        return new MapTeamPlayers(
                this.playerAdapter,
                this.eliminatedService,
                this.leaderId,
                this.players.entrySet().stream()
                        .filter(entry -> !entry.getKey().equals(playerId))
                        .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry::getValue)
                        )
        );
    }

    @Override
    public @NotNull TeamPlayers match(@NotNull Predicate<GamePlayer> predicate) {
        Map<UUID, GamePlayer> filteredPlayers = this.players.entrySet().stream()
                .filter(entry -> predicate.test(entry.getValue()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue)
                );
        return new MapTeamPlayers(
                this.playerAdapter,
                this.eliminatedService,
                this.leaderId,
                filteredPlayers
        );
    }

    @Override
    public @NotNull Optional<GamePlayer> player(@NotNull UUID memberId) {
        return Optional.ofNullable(this.players.get(memberId));
    }

    @Override
    public @NotNull GamePlayer leader() {
        return this.players.get(this.leaderId);
    }

    @Override
    public @NotNull List<GamePlayer> toList() {
        return this.players.values().stream().toList();
    }

    @Override
    public @NotNull Iterator<GamePlayer> iterator() {
        return this.players.values().iterator();
    }

    @Override
    public String toString() {
        return "MapTeamPlayers{" +
                "playerAdapter=" + playerAdapter +
                ", eliminatedService=" + eliminatedService +
                ", leaderId=" + leaderId +
                ", players=" + players +
                '}';
    }
}

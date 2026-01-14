package com.goneworlds.core.daemon.spectator;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

/**
 * Service for managing spectator state and operations.
 * Handles adding/removing spectators, changing targets, and validation.
 */
@Singleton
public class SpectatorService {
    private static final Logger LOGGER = LoggerFactory.getLogger(SpectatorService.class);

    private final Plugin plugin;
    private final PlayerAdapter playerAdapter;
    private final TeamService teamService;
    private final SpectatorRepository spectatorRepository;

    @Inject
    public SpectatorService(
            Plugin plugin,
            PlayerAdapter playerAdapter,
            TeamService teamService,
            SpectatorRepository spectatorRepository
    ) {
        this.plugin = plugin;
        this.playerAdapter = playerAdapter;
        this.teamService = teamService;
        this.spectatorRepository = spectatorRepository;
    }

    public boolean isSpectating(@NotNull UUID playerUuid) {
        return this.spectatorRepository.exists(playerUuid);
    }

    public @NotNull Optional<GamePlayer> getSpectatorTarget(@NotNull UUID spectatorUuid) {
        return this.spectatorRepository.getTarget(spectatorUuid);
    }

    public void addSpectator(@NotNull Player player, @NotNull GamePlayer targetGamePlayer) {
        Preconditions.checkNotNull(player, "player cannot be null");
        Preconditions.checkNotNull(targetGamePlayer, "targetGamePlayer cannot be null");
        Preconditions.checkArgument(player.isConnected(), "player must be connected");

        UUID playerId = player.getUniqueId();

        // Validate player isn't already spectating
        if (this.spectatorRepository.exists(playerId)) {
            throw new IllegalStateException("Player " + playerId + " is already spectating");
        }

        // Validate player isn't trying to spectate themselves
        if (playerId.equals(targetGamePlayer.id())) {
            throw new IllegalArgumentException("Player cannot spectate themselves");
        }

        // Validate target exists and is online
        Player target = this.playerAdapter.fromUuid(targetGamePlayer.id()).orElse(null);
        if (target == null || !target.isConnected()) {
            throw new IllegalArgumentException("Target player " + targetGamePlayer.id() + " is not online");
        }

        // Save and fire event
        this.spectatorRepository.save(playerId, targetGamePlayer);
        this.plugin.getServer().getPluginManager().callEvent(
                new SpectatorToggleOnEvent(player, targetGamePlayer)
        );

        LOGGER.debug("Player {} is now spectating {}", playerId, targetGamePlayer.id());
    }

    /**
     * Remove a player from spectator mode.
     * Fires SpectatorToggleOffEvent if the player was spectating.
     *
     * @param playerId The spectator's UUID
     * @return true if the player was removed, false if they weren't spectating
     */
    public boolean removeSpectator(@NotNull UUID playerId) {
        Preconditions.checkNotNull(playerId, "playerId cannot be null");

        GamePlayer target = this.spectatorRepository.remove(playerId);
        if (target != null) {
            this.plugin.getServer().getPluginManager().callEvent(
                    new SpectatorToggleOffEvent(playerId)
            );
            LOGGER.debug("Player {} is no longer spectating", playerId);
            return true;
        }
        return false;
    }

    /**
     * Change the spectator's target to another player on the same team.
     * Randomly selects a different team member to spectate.
     *
     * @param player The spectator player
     * @throws IllegalArgumentException if player is not spectating or no other team members exist
     */
    public void changeTarget(@NotNull Player player) {
        Preconditions.checkNotNull(player, "player cannot be null");
        Preconditions.checkArgument(player.isConnected(), "player must be connected");

        UUID playerId = player.getUniqueId();

        // Get current target
        GamePlayer currentTarget = this.spectatorRepository.getTarget(playerId).orElse(null);
        if (currentTarget == null) {
            LOGGER.warn("Cannot change target - player {} is not spectating", playerId);
            player.sendMessage(Component.text("You are not spectating anyone", NamedTextColor.RED));
            return;
        }

        // Find target's team
        Team targetTeam = this.teamService.findTeamByPlayerId(currentTarget.id()).orElse(null);
        if (targetTeam == null) {
            LOGGER.warn("Cannot change target - team not found for player {}", currentTarget.id());
            player.sendMessage(Component.text("Target team not found", NamedTextColor.RED));
            return;
        }

        // Get other team members (excluding current target)
        List<GamePlayer> otherTeamPlayers = targetTeam.players()
                .online()
                .except(Set.of(currentTarget.id()))
                .toList();

        if (otherTeamPlayers.isEmpty()) {
            player.sendMessage(Component.text("No other team members to spectate", NamedTextColor.YELLOW));
            return;
        }

        // Randomly select new target
        Collections.shuffle(otherTeamPlayers);
        GamePlayer newTargetGamePlayer = otherTeamPlayers.getFirst();

        // New target is supposed to be online
        Player newTarget = this.playerAdapter.fromUuid(newTargetGamePlayer.id()).orElse(null);
        if (newTarget == null || !newTarget.isConnected()) {
            LOGGER.warn("New target {} is not online", newTargetGamePlayer.id());
            return;
        }

        // Update repository with new target
        this.spectatorRepository.save(playerId, newTargetGamePlayer);

        // Teleport to new target and notify
        player.teleportAsync(newTarget.getLocation());
        player.sendMessage(
                Component.text("You are now spectating ", NamedTextColor.WHITE)
                        .append(newTargetGamePlayer.teamPrefixDisplayName())
        );

        LOGGER.debug("Player {} changed spectator target from {} to {}",
                playerId, currentTarget.id(), newTargetGamePlayer.id());
    }

    /**
     * Get all players currently spectating a specific target.
     *
     * @param targetId The target player's UUID
     * @return Collection of spectator UUIDs
     */
    public @NotNull Collection<UUID> getSpectatorsByTarget(@NotNull UUID targetId) {
        return this.spectatorRepository.getSpectatorsByTarget(targetId);
    }

    /**
     * Get the total number of active spectators.
     *
     * @return Number of players currently spectating
     */
    public int getSpectatorCount() {
        return this.spectatorRepository.size();
    }
}
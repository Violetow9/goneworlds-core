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
 * Created by Violetow9 on 10/24/24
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

    public void addSpectator(@NotNull Player player, @NotNull GamePlayer targetGamePlayer) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        this.spectatorRepository.save(player.getUniqueId(), targetGamePlayer);
        this.plugin.getServer().getPluginManager().callEvent(new SpectatorToggleOnEvent(player, targetGamePlayer));
    }

    public void changeTarget(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();
        GamePlayer targetGamePlayer = this.spectatorRepository.getTarget(playerId).orElse(null);
        if (targetGamePlayer == null) {
            LOGGER.warn("Target not found for player {}", playerId);
            return;
        }

        Team targetTeam = this.teamService.findTeamByPlayerId(targetGamePlayer.id()).orElse(null);
        if (targetTeam == null) {
            LOGGER.warn("Team not found for player {}", targetGamePlayer.id());
            return;
        }

        List<GamePlayer> otherTeamPlayers = targetTeam.players().except(Set.of(targetGamePlayer.id())).toList();
        Collections.shuffle(otherTeamPlayers);

        GamePlayer newTargetGamePlayer;
        try {
            newTargetGamePlayer = otherTeamPlayers.getFirst();
        } catch (NoSuchElementException e) {
            LOGGER.error("No other team players found for team {}", targetTeam.id());
            return;
        }

        this.spectatorRepository.save(playerId, newTargetGamePlayer);

        Player newTarget = this.playerAdapter
                .fromUuid(newTargetGamePlayer.id())
                .orElse(null);
        if (newTarget == null || !newTarget.isConnected()) {
            LOGGER.warn("New target not found for player {}", playerId);
            return;
        }

        player.teleportAsync(newTarget.getLocation());
        player.sendMessage(Component.text("You are now spectating", NamedTextColor.WHITE)
                .appendSpace()
                .append(newTargetGamePlayer.teamPrefixDisplayName())
        );
    }
}

package com.goneworlds.core.daemon.team;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.proto.game.CreationTeam;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Created by Violetow9 on 5/27/25
 */

public class TeamMapper {
    private final PlayerAdapter playerAdapter;
    private final EliminatedService eliminatedService;

    @Inject
    public TeamMapper(
            PlayerAdapter playerAdapter,
            EliminatedService eliminatedService
    ) {
        this.playerAdapter = playerAdapter;
        this.eliminatedService = eliminatedService;
    }

    public @NotNull Team fromCreation(@NotNull CreationTeam creationTeam) {
        TeamColor color = TeamColor.fromCreation(creationTeam.getColor());
        Component teamColoredName = Component.text(creationTeam.getSymbol(), color.textColor());
        UUID leaderId = UUID.fromString(creationTeam.getLeader().getId());

        Map<UUID, GamePlayer> playerMap = new HashMap<>();
        for (CreationTeam.Member creationMember : creationTeam.getMembersList()) {
            UUID playerId = UUID.fromString(creationMember.getId());
            String playerName = creationMember.getName();
            // TODO: Replace with creationMember.getHeroId() once proto is updated
            String heroId = "assassin"; // Default hero until proto includes hero_id
            TextComponent coloredName = Component.text(playerName, color.textColor());
            GamePlayer gamePlayer = new GamePlayer(
                    playerId,
                    playerName,
                    coloredName,
                    teamColoredName
                            .appendSpace()
                            .append(coloredName),
                    heroId
            );
            playerMap.put(playerId, gamePlayer);
        }

        TeamPlayers teamPlayers = new MapTeamPlayers(
                this.playerAdapter,
                this.eliminatedService,
                leaderId,
                playerMap
        );

        return new Team(
                creationTeam.getId(),
                color.textColor(),
                teamColoredName,
                teamPlayers
        );
    }
}

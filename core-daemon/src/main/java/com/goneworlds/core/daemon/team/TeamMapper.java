package com.goneworlds.core.daemon.team;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.hero.HeroService;
import com.goneworlds.core.daemon.player.BukkitGamePlayerEntity;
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
    private final HeroService heroService;

    @Inject
    public TeamMapper(
            PlayerAdapter playerAdapter,
            EliminatedService eliminatedService,
            HeroService heroService
    ) {
        this.playerAdapter = playerAdapter;
        this.eliminatedService = eliminatedService;
        this.heroService = heroService;
    }

    public @NotNull Team fromCreation(@NotNull CreationTeam creationTeam) {
        TeamColor color = TeamColor.fromCreation(creationTeam.getColor());
        Component teamColoredName = Component.text(creationTeam.getSymbol(), color.textColor());
        UUID leaderId = UUID.fromString(creationTeam.getLeader().getId());

        Map<UUID, GamePlayer> playerMap = new HashMap<>();
        for (CreationTeam.Member creationMember : creationTeam.getMembersList()) {
            UUID playerId = UUID.fromString(creationMember.getId());
            String playerName = creationMember.getName();
            String heroSlug = creationMember.getSelectedHeroSlug();
            TextComponent coloredName = Component.text(playerName, color.textColor());

            Hero hero = this.heroService.findBySlug(heroSlug).orElseThrow();

            GamePlayer gamePlayer = new GamePlayer(
                    playerId,
                    playerName,
                    coloredName,
                    teamColoredName
                            .appendSpace()
                            .append(coloredName),
                    new BukkitGamePlayerEntity(this.playerAdapter, playerId),
                    hero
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

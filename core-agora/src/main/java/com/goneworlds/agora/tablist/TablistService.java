package com.goneworlds.agora.tablist;

import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/01/2026
 */

@Singleton
public class TablistService {
    private final Scoreboard scoreboard;

    @Inject
    public TablistService(Scoreboard scoreboard) {
        this.scoreboard = scoreboard;
    }

    private static @NotNull NamedTextColor asNamedTextColor(@NotNull TextColor color) {
        if (color instanceof NamedTextColor named) {
            return named;
        }
        return NamedTextColor.nearestTo(color);
    }

    public void addPlayer(@NotNull PlayerProfile playerProfile) {
        TablistRole tablistRole = TablistRole.resolve(playerProfile.role(), playerProfile.rank());

        Team team = this.scoreboard.getTeam(tablistRole.teamName());
        if (team == null) {
            team = createOrUpdateTeam(tablistRole);
        }

        team.addEntry(playerProfile.name().realName());
    }

    public void removePlayer(@NotNull PlayerProfile playerProfile) {
        Team currentTeam = this.scoreboard.getEntryTeam(playerProfile.name().displayName());
        if (currentTeam != null) {
            currentTeam.removeEntry(playerProfile.name().realName());
        }
    }

    public @NotNull Team createOrUpdateTeam(@NotNull TablistRole tablistRole) {
        String teamName = tablistRole.teamName();
        Team team = this.scoreboard.getTeam(teamName);

        if (team == null) {
            team = this.scoreboard.registerNewTeam(teamName);
        }

        team.prefix(tablistRole.prefix().appendSpace());
        team.color(asNamedTextColor(tablistRole.color()));
        team.setOption(Team.Option.NAME_TAG_VISIBILITY, Team.OptionStatus.ALWAYS);

        return team;
    }
}

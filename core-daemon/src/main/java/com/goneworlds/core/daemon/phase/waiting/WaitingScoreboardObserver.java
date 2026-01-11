package com.goneworlds.core.daemon.phase.waiting;

import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.scoreboard.Scoreboard;

/**
 * Created by Violetow9 on 6/19/25
 */

@Singleton
public class WaitingScoreboardObserver implements PhaseObserver {
    private final TeamService teamService;
    private final Scoreboard scoreboard;

    @Inject
    public WaitingScoreboardObserver(
            TeamService teamService,
            Scoreboard scoreboard
    ) {
        this.scoreboard = scoreboard;
        this.teamService = teamService;
    }

    @Override
    public void onStart() {
        for (Team team : this.teamService.getTeams()) {
            org.bukkit.scoreboard.Team scoreboardTeam = scoreboard.registerNewTeam(team.id());
            scoreboardTeam.prefix(team.name().appendSpace());
            scoreboardTeam.color(team.color());
            scoreboardTeam.setAllowFriendlyFire(false);
            scoreboardTeam.setCanSeeFriendlyInvisibles(false);
            scoreboardTeam.setOption(
                    org.bukkit.scoreboard.Team.Option.NAME_TAG_VISIBILITY,
                    org.bukkit.scoreboard.Team.OptionStatus.ALWAYS
            );
            scoreboardTeam.setOption(
                    org.bukkit.scoreboard.Team.Option.COLLISION_RULE,
                    org.bukkit.scoreboard.Team.OptionStatus.NEVER
            );

            for (GamePlayer otherGamePlayer : team.players()) {
                scoreboardTeam.addEntry(otherGamePlayer.name());
            }
        }
    }

    @Override
    public void onEnd() {

    }
}

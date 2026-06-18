package com.goneworlds.core.daemon.mythicmobs.condition;

import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import io.lumine.mythic.api.adapters.AbstractEntity;
import io.lumine.mythic.api.skills.conditions.IEntityComparisonCondition;
import io.lumine.mythic.bukkit.BukkitAdapter;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.Optional;

@Singleton
public class IsAllyCondition implements IEntityComparisonCondition {
    private final TeamService teamService;

    @Inject
    public IsAllyCondition(TeamService teamService) {
        this.teamService = teamService;
    }

    @Override
    public boolean check(AbstractEntity caster, AbstractEntity target) {
        Entity casterEntity = BukkitAdapter.adapt(caster);
        Entity targetEntity = BukkitAdapter.adapt(target);

        // Both must be players
        if (!(casterEntity instanceof Player casterPlayer)) {
            return false;
        }
        if (!(targetEntity instanceof Player targetPlayer)) {
            return false;
        }

        // Don't target yourself
        if (casterPlayer.getUniqueId().equals(targetPlayer.getUniqueId())) {
            return false;
        }

        Optional<Team> casterTeamOpt = this.teamService.findTeamByPlayerId(casterPlayer.getUniqueId());
        Optional<Team> targetTeamOpt = this.teamService.findTeamByPlayerId(targetPlayer.getUniqueId());

        // If either player is not in a team, they cannot be determined as enemy/ally
        if (casterTeamOpt.isEmpty() || targetTeamOpt.isEmpty()) {
            return false;
        }

        return casterTeamOpt.get().id().equals(targetTeamOpt.get().id());
    }
}

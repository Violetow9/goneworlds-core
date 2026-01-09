package com.goneworlds.core.daemon.phase.ending;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * Created by Violetow9 on 5/27/25
 */

@Singleton
public class EndingPhaseObserver implements PhaseObserver {
    private final PlayerAdapter playerAdapter;
    private final TeamService teamService;

    @Inject
    public EndingPhaseObserver(
            PlayerAdapter playerAdapter,
            TeamService teamService
    ) {
        this.playerAdapter = playerAdapter;
        this.teamService = teamService;
    }

    @Override
    public void onStart() {
        for (Team team : this.teamService.getTeams()) {
            for (GamePlayer gamePlayer : team.players().online()) {
                Player bukkitPlayer = this.playerAdapter.fromUuid(gamePlayer.id())
                        .orElse(null);
                if (bukkitPlayer == null || !bukkitPlayer.isConnected()) {
                    continue;
                }

                bukkitPlayer.clearActivePotionEffects();
                bukkitPlayer.setGameMode(GameMode.CREATIVE);
                bukkitPlayer.setWalkSpeed(0.2f);
                bukkitPlayer.setAllowFlight(true);
                bukkitPlayer.setFlySpeed(0.2f);
                bukkitPlayer.setFlying(true);
                bukkitPlayer.getInventory().clear();
                bukkitPlayer.getInventory().setArmorContents(new ItemStack[0]);
                bukkitPlayer.updateInventory();
            }
        }
    }

    @Override
    public void onEnd() {

    }
}

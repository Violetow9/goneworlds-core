package com.goneworlds.core.daemon.elimination;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.dropout.DropOut;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerService;
import com.goneworlds.core.daemon.spectator.SpectatorService;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.goneworlds.core.daemon.world.WorldPosition;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;

/**
 * Created by Violetow9 on 1/29/25
 */

@Singleton
public class EliminationListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(EliminationListener.class);

    private final Plugin plugin;
    private final PlayerAdapter playerAdapter;
    private final SpectatorService spectatorService;
    private final EliminationService eliminationService;
    private final TeamService teamService;
    private final GamePlayerService gamePlayerService;

    @Inject
    public EliminationListener(
            Plugin plugin,
            PlayerAdapter playerAdapter,
            SpectatorService spectatorService,
            EliminationService eliminationService,
            TeamService teamService,
            GamePlayerService gamePlayerService
    ) {
        this.plugin = plugin;
        this.playerAdapter = playerAdapter;
        this.spectatorService = spectatorService;
        this.eliminationService = eliminationService;
        this.teamService = teamService;
        this.gamePlayerService = gamePlayerService;
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        Team victimTeam = this.teamService
                .findTeamByPlayerId(victim.getUniqueId())
                .orElse(null);
        if (victimTeam == null) {
            LOGGER.warn("Player {} died but is not in a team", victim.getName());
            return;
        }

        GamePlayer victimGamePlayer = victimTeam.players()
                .player(victim.getUniqueId())
                .orElse(null);
        if (victimGamePlayer == null) {
            LOGGER.warn("Player {} died but has not a valid team player", victim.getName());
            return;
        }

        event.setCancelled(true);
        LOGGER.info("Player {} died", victim.getName());

        Entity causingEntity = event.getDamageSource().getCausingEntity();
        if (!(causingEntity instanceof Player killer)) {
            this.eliminationService.eliminate(new Elimination(
                    victimGamePlayer,
                    victimTeam,
                    EliminationReason.ENVIRONMENT,
                    new DropOut(
                            WorldPosition.fromLocation(victim.getLocation()),
                            Arrays.asList(victim.getInventory().getContents())
                    ),
                    new CompositeEliminationExecutor(List.of(
                            new MessageEliminationExecutor(
                                    this.plugin,
                                    victimGamePlayer,
                                    new EnvironmentEliminationMessageBuilder()
                            ),
                            new PrepareVictimEliminationExecutor(
                                    victim
                            )
                    ))
            ));
            return;
        }

        GamePlayer killerGamePlayer = this.gamePlayerService
                .getById(killer.getUniqueId())
                .orElse(null);
        if (killerGamePlayer == null) {
            LOGGER.warn("Killer team player not found for player {}", killer.getName());
            return;
        }

        this.eliminationService.eliminate(new Elimination(
                victimGamePlayer,
                victimTeam,
                EliminationReason.PLAYER,
                new DropOut(
                        WorldPosition.fromLocation(victim.getLocation()),
                        Arrays.asList(victim.getInventory().getContents())
                ),
                new CompositeEliminationExecutor(List.of(
                        new MessageEliminationExecutor(
                                this.plugin,
                                victimGamePlayer,
                                new KillEliminationMessageBuilder(killerGamePlayer)
                        ),
                        new KillerKillEliminationExecutor(
                                this.playerAdapter,
                                victimGamePlayer,
                                killerGamePlayer
                        ),
                        new VictimKillEliminationExecutor(
                                this.playerAdapter,
                                victimGamePlayer,
                                killerGamePlayer
                        ),
                        new PrepareVictimEliminationExecutor(
                                victim
                        ),
                        new TeamEliminationExecutor(
                                victimTeam,
                                new AddSpectatorEliminationExecutor(
                                        this.spectatorService,
                                        victim,
                                        killerGamePlayer
                                )
                        )
                ))
        ));
    }
}

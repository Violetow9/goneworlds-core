package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.hero.HeroService;
import com.goneworlds.core.daemon.phase.Phase;
import com.goneworlds.core.daemon.phase.PhaseService;
import com.goneworlds.core.daemon.player.BukkitGamePlayerEntity;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.team.MapTeamPlayers;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamRepository;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Server;
import org.bukkit.plugin.PluginManager;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Development task that creates fake teams after a delay.
 */

public class FakeGameCreationTask implements PostLoadTask {
    private static final int DELAY_SECONDS = 5;

    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final Server server;
    private final PlayerAdapter playerAdapter;
    private final EliminatedService eliminatedService;
    private final TeamRepository teamRepository;
    private final PhaseService phaseService;
    private final HeroService heroService;

    @Inject
    public FakeGameCreationTask(
            TaskService taskService,
            PluginManager pluginManager,
            Server server,
            PlayerAdapter playerAdapter,
            EliminatedService eliminatedService,
            TeamRepository teamRepository,
            PhaseService phaseService,
            HeroService heroService
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
        this.server = server;
        this.playerAdapter = playerAdapter;
        this.eliminatedService = eliminatedService;
        this.teamRepository = teamRepository;
        this.phaseService = phaseService;
        this.heroService = heroService;
    }

    @Override
    public void run() {
        Hero hero = this.heroService.findAll().getFirst();

        this.taskService.newSyncDelayedTask(() -> {
            UUID wimongatoId = UUID.fromString("6f533c61-c021-4a0b-8a70-3b93697d17f3");
            UUID wimagateeId = UUID.fromString("9787e53f-f95c-4ecd-93d4-fd1dfb3c3c23");

            this.teamRepository.saveAll(List.of(
                    new Team(
                            UUID.randomUUID().toString(),
                            NamedTextColor.RED,
                            Component.text("Red", NamedTextColor.RED),
                            new MapTeamPlayers(
                                    this.playerAdapter,
                                    this.eliminatedService,
                                    wimongatoId,
                                    Map.of(
                                            wimongatoId,
                                            new GamePlayer(
                                                    wimongatoId,
                                                    "Wimongato",
                                                    Component.text("Wimongato", NamedTextColor.RED),
                                                    Component.text("Wimongato", NamedTextColor.RED),
                                                    new BukkitGamePlayerEntity(this.playerAdapter, wimongatoId),
                                                    hero
                                            ),
                                            wimagateeId,
                                            new GamePlayer(
                                                    wimagateeId,
                                                    "Wimagatee",
                                                    Component.text("Wimagatee", NamedTextColor.RED),
                                                    Component.text("Wimagatee", NamedTextColor.RED),
                                                    new BukkitGamePlayerEntity(this.playerAdapter, wimagateeId),
                                                    hero
                                            )
                                    )
                            )
                    )
            ));
            this.phaseService.changePhase(Phase.WAITING);
        }, DELAY_SECONDS * 20).execute();
    }
}

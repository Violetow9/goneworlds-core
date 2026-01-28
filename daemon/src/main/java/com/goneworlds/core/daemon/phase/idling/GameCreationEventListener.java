package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.daemon.phase.Phase;
import com.goneworlds.core.daemon.phase.PhaseService;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamRepository;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.PluginManager;

import java.util.List;

@Singleton
public class GameCreationEventListener implements Listener {
    private final PluginManager pluginManager;
    private final TeamRepository teamRepository;
    private final PhaseService phaseService;

    @Inject
    public GameCreationEventListener(
            PluginManager pluginManager,
            TeamRepository teamRepository,
            PhaseService phaseService
    ) {
        this.pluginManager = pluginManager;
        this.teamRepository = teamRepository;
        this.phaseService = phaseService;
    }

    @EventHandler
    public void onCreation(GameCreationEvent event) {
        List<Team> teams = event.getTeams();

        try {
            this.teamRepository.saveAll(teams);
            this.phaseService.changePhase(Phase.WAITING);
        } catch (Exception e) {
            this.pluginManager.callEvent(new GameCreationFailedEvent(e.getMessage()));
        }
    }
}

package com.goneworlds.daemon.phase.starting;

import com.goneworlds.daemon.phase.PhaseEndEvent;
import com.goneworlds.daemon.phase.running.world.GameWorldBinding;
import com.goneworlds.daemon.phase.running.world.GameWorldConfig;
import com.goneworlds.daemon.phase.running.world.spawn.SpawnRandomizer;
import com.goneworlds.daemon.team.Team;
import com.goneworlds.daemon.team.TeamService;
import com.goneworlds.daemon.team.TeamSpawnRepository;
import com.goneworlds.daemon.world.WorldPosition;
import com.google.inject.Inject;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.Random;

/**
 * Created by Violetow9 on 5/27/25
 */

public class TeamSpawnStartingPhaseListener implements Listener {
    private static final Random RANDOM = new Random();

    private final GameWorldConfig gameWorldConfig;
    private final World world;
    private final SpawnRandomizer spawnRandomizer;
    private final TeamService teamService;
    private final TeamSpawnRepository teamSpawnRepository;

    @Inject
    public TeamSpawnStartingPhaseListener(
            GameWorldConfig gameWorldConfig,
            @GameWorldBinding World world,
            SpawnRandomizer spawnRandomizer,
            TeamService teamService,
            TeamSpawnRepository teamSpawnRepository
    ) {
        this.gameWorldConfig = gameWorldConfig;
        this.world = world;
        this.spawnRandomizer = spawnRandomizer;
        this.teamService = teamService;
        this.teamSpawnRepository = teamSpawnRepository;
    }

    @EventHandler
    public void onEnd(PhaseEndEvent event) {
        for (Team team : this.teamService.getTeams().alive()) {
            WorldPosition randomSpawn = this.gameWorldConfig.spawns()
                    .get(RANDOM.nextInt(this.gameWorldConfig.spawns().size()));
            randomSpawn = this.spawnRandomizer.randomize(randomSpawn);

            Location location = randomSpawn.toLocation(this.world);
            this.teamSpawnRepository.save(team.id(), location);
        }
    }
}

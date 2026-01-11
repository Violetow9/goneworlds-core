package com.goneworlds.core.daemon.phase.starting;

import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.running.world.GameWorldBinding;
import com.goneworlds.core.daemon.phase.running.world.GameWorldConfig;
import com.goneworlds.core.daemon.phase.running.world.spawn.SpawnRandomizer;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.goneworlds.core.daemon.team.TeamSpawnRepository;
import com.goneworlds.core.daemon.world.WorldPosition;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.Location;
import org.bukkit.World;

import java.util.Random;

/**
 * Created by Violetow9 on 5/27/25
 */


@Singleton
public class TeamSpawnStartingPhaseObserver implements PhaseObserver {
    private static final Random RANDOM = new Random();

    private final GameWorldConfig gameWorldConfig;
    private final World world;
    private final SpawnRandomizer spawnRandomizer;
    private final TeamService teamService;
    private final TeamSpawnRepository teamSpawnRepository;

    @Inject
    public TeamSpawnStartingPhaseObserver(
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

    @Override
    public void onStart() {

    }

    @Override
    public void onEnd() {
        for (Team team : this.teamService.getTeams().alive()) {
            WorldPosition randomSpawn = this.gameWorldConfig.spawns()
                    .get(RANDOM.nextInt(this.gameWorldConfig.spawns().size()));
            randomSpawn = this.spawnRandomizer.randomize(randomSpawn);

            Location location = randomSpawn.toLocation(this.world);
            this.teamSpawnRepository.save(team.id(), location);
        }
    }
}

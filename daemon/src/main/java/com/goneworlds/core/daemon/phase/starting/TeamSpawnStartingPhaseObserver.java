package com.goneworlds.core.daemon.phase.starting;

import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.map.game.randomizer.SpawnRandomizer;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.goneworlds.core.daemon.team.TeamSpawnRepository;
import com.goneworlds.core.daemon.world.WorldPosition;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;

import java.util.Random;

/**
 * Created by Violetow9 on 5/27/25
 */


@Singleton
public class TeamSpawnStartingPhaseObserver implements PhaseObserver {
    private static final Random RANDOM = new Random();

    private final Plugin plugin;
    private final GameMap gameMap;
    private final SpawnRandomizer spawnRandomizer;
    private final TeamService teamService;
    private final TeamSpawnRepository teamSpawnRepository;

    @Inject
    public TeamSpawnStartingPhaseObserver(
            Plugin plugin,
            GameMap gameMap,
            SpawnRandomizer spawnRandomizer,
            TeamService teamService,
            TeamSpawnRepository teamSpawnRepository
    ) {
        this.plugin = plugin;
        this.gameMap = gameMap;
        this.spawnRandomizer = spawnRandomizer;
        this.teamService = teamService;
        this.teamSpawnRepository = teamSpawnRepository;
    }

    @Override
    public void onStart() {

    }

    @Override
    public void onEnd() {
        World world = this.plugin.getServer().getWorld(this.gameMap.worldName());
        if (world == null) {
            throw new IllegalStateException("Game world " + this.gameMap.worldName() + " not found for team spawns");
        }

        for (Team team : this.teamService.getTeams().alive()) {
            WorldPosition randomSpawn = this.gameMap.spawnPoints().get(RANDOM.nextInt(this.gameMap.spawnPoints().size()));
            randomSpawn = this.spawnRandomizer.randomize(randomSpawn);

            Location location = randomSpawn.toLocation(world);
            this.teamSpawnRepository.save(team.id(), location);
        }
    }
}

package com.goneworlds.core.daemon.team;

import com.google.inject.Singleton;
import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Created by Violetow9 on 6/24/24
 */

@Singleton
public class InMemoryTeamSpawnRepository implements TeamSpawnRepository {
    private final Map<String, Location> spawns = new HashMap<>();

    @Override
    public @NotNull Optional<Location> spawn(@NotNull String teamId) {
        return Optional.ofNullable(this.spawns.get(teamId));
    }

    @Override
    public void save(@NotNull String teamId, @NotNull Location location) {
        this.spawns.put(teamId, location);
    }

    @Override
    public void remove(@NotNull String teamId) {
        this.spawns.remove(teamId);
    }
}

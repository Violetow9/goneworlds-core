package com.goneworlds.core.daemon.team;

import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 6/24/24
 */

public interface TeamSpawnRepository {
    @NotNull Optional<Location> spawn(@NotNull String teamId);

    void save(@NotNull String teamId, @NotNull Location location);

    void remove(@NotNull String teamId);
}

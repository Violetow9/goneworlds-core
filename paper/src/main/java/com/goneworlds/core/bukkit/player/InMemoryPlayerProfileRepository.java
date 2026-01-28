package com.goneworlds.core.bukkit.player;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 on 11/4/25
 */

@Singleton
public class InMemoryPlayerProfileRepository implements PlayerProfileRepository {
    private final Map<UUID, PlayerProfile> profiles = new ConcurrentHashMap<>();

    @Override
    public @NotNull Optional<PlayerProfile> getById(@NotNull UUID playerId) {
        return Optional.ofNullable(this.profiles.get(playerId));
    }

    @Override
    public void save(@NotNull PlayerProfile profile) {
        this.profiles.put(profile.id(), profile);
    }

    @Override
    public void delete(@NotNull UUID playerId) {
        this.profiles.remove(playerId);
    }
}

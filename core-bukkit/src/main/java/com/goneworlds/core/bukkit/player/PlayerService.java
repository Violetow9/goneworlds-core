package com.goneworlds.core.bukkit.player;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 11/4/25
 */

@Singleton
public class PlayerService {
    private final PlayerProfileRepository playerProfileRepository;

    @Inject
    public PlayerService(PlayerProfileRepository playerProfileRepository) {
        this.playerProfileRepository = playerProfileRepository;
    }

    public @NotNull Optional<PlayerProfile> getProfileById(@NotNull UUID playerId) {
        return this.playerProfileRepository.getById(playerId);
    }

    public void disconnect(@NotNull UUID playerId) {
        this.playerProfileRepository.delete(playerId);
    }
}

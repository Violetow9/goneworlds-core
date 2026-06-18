package com.goneworlds.core.daemon.eliminated;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 31/01/2025
 */

@Singleton
public class EliminatedService {
    private final EliminatedRepository eliminatedRepository;

    @Inject
    public EliminatedService(EliminatedRepository eliminatedRepository) {
        this.eliminatedRepository = eliminatedRepository;
    }

    public boolean isEliminated(@NotNull UUID playerId) {
        Preconditions.checkNotNull(playerId);
        return this.eliminatedRepository.contains(playerId);
    }

    public boolean isAlive(@NotNull UUID playerId) {
        Preconditions.checkNotNull(playerId);
        return !this.eliminatedRepository.contains(playerId);
    }

    public @NotNull Optional<Eliminated> getEliminated(@NotNull UUID playerId) {
        Preconditions.checkNotNull(playerId);
        return this.eliminatedRepository.get(playerId);
    }

    public void saveEliminated(@NotNull Eliminated eliminated) {
        Preconditions.checkNotNull(eliminated);
        this.eliminatedRepository.add(eliminated);
    }

    public void revive(@NotNull UUID playerId) {
        Preconditions.checkNotNull(playerId);
        this.eliminatedRepository.remove(playerId);
    }
}

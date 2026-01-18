package com.goneworlds.core.daemon.ability.cooldown;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

public interface CooldownRepository {

    void add(@NotNull CooldownEntry entry);

    void remove(@NotNull UUID playerId, @NotNull String abilityId);

    @NotNull Optional<CooldownEntry> find(@NotNull UUID playerId, @NotNull String abilityId);

    void clearPlayer(@NotNull UUID playerId);

    void clearExpired();
}

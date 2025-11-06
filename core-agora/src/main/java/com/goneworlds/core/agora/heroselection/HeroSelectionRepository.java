package com.goneworlds.core.agora.heroselection;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 06/01/2025
 */

public interface HeroSelectionRepository {
    @NotNull Optional<HeroSelection> getByPlayerId(@NotNull UUID playerId);

    void save(@NotNull UUID playerId, @NotNull HeroSelection heroSelection);

    void deleteByPlayerId(@NotNull UUID playerId);

    @NotNull Collection<HeroSelection> getAll();
}

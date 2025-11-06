package com.goneworlds.core.agora.heroselection;

import org.jetbrains.annotations.NotNull;

import java.util.*;

/**
 * Created by Violetow9 on 08/01/2025
 */


public class InMemoryHeroSelectionRepository implements HeroSelectionRepository {
    private final Map<UUID, HeroSelection> heroSelections = new HashMap<>();

    @Override
    public @NotNull Optional<HeroSelection> getByPlayerId(@NotNull UUID playerId) {
        return Optional.ofNullable(this.heroSelections.get(playerId));
    }

    @Override
    public void save(@NotNull UUID playerId, @NotNull HeroSelection heroSelection) {
        this.heroSelections.put(playerId, heroSelection);
    }

    @Override
    public void deleteByPlayerId(@NotNull UUID playerId) {
        this.heroSelections.remove(playerId);
    }

    @Override
    public @NotNull Collection<HeroSelection> getAll() {
        return this.heroSelections.values();
    }
}

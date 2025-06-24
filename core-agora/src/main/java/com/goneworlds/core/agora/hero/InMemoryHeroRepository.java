package com.goneworlds.core.agora.hero;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class InMemoryHeroRepository implements HeroRepository {
    private final Map<String, Hero> heroes = new HashMap<>();

    @Override
    public @NotNull Collection<Hero> getAll() {
        return this.heroes.values();
    }

    @Override
    public @NotNull Optional<Hero> getById(@NotNull String heroId) {
        return Optional.ofNullable(this.heroes.get(heroId));
    }

    @Override
    public void save(@NotNull Hero hero) {
        this.heroes.put(hero.id(), hero);
    }

    @Override
    public void delete(@NotNull String heroId) {
        this.heroes.remove(heroId);
    }
}

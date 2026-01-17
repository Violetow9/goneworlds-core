package com.goneworlds.agora.hero;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class InMemoryHeroRepository implements HeroRepository {
    private final List<Hero> heroes = new ArrayList<>();

    @Override
    public @NotNull List<Hero> getAll() {
        return this.heroes;
    }

    @Override
    public @NotNull Optional<Hero> getBySlug(@NotNull String heroId) {
        return this.heroes.stream()
                .filter(hero -> hero.slug().equals(heroId))
                .findFirst();
    }

    @Override
    public void save(@NotNull Hero hero) {
        this.heroes.add(hero);
    }

    @Override
    public void delete(@NotNull String heroId) {
        this.heroes.removeIf(hero -> hero.slug().equals(heroId));
    }
}

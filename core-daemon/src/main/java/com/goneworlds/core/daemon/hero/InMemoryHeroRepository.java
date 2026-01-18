package com.goneworlds.core.daemon.hero;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Singleton
public class InMemoryHeroRepository implements HeroRepository {
    private final Map<String, Hero> heroes;

    @Inject
    public InMemoryHeroRepository(Map<String, Hero> heroes) {
        this.heroes = heroes;
    }

    @Override
    public @NotNull Optional<Hero> findBySlug(@NotNull String slug) {
        return Optional.ofNullable(this.heroes.get(slug));
    }

    @Override
    public @NotNull List<Hero> findAll() {
        return List.copyOf(this.heroes.values());
    }
}

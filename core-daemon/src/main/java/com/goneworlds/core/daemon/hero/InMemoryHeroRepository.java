package com.goneworlds.core.daemon.hero;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Singleton
public class InMemoryHeroRepository implements HeroRepository {
    private final Map<String, Hero> heroes;

    @Inject
    public InMemoryHeroRepository(HeroConfig heroConfig) {
        this.heroes = heroConfig.heroes()
                .stream()
                .collect(Collectors.toMap(Hero::id, Function.identity()));
    }

    @Override
    public @NotNull Optional<Hero> findById(@NotNull String id) {
        return Optional.ofNullable(this.heroes.get(id));
    }

    @Override
    public @NotNull List<Hero> findAll() {
        return List.copyOf(this.heroes.values());
    }
}

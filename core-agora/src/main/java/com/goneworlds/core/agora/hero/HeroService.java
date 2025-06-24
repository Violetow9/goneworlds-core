package com.goneworlds.core.agora.hero;

import com.google.common.collect.ImmutableList;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroService {
    private final HeroRepository heroRepository;

    @Inject
    public HeroService(HeroRepository heroRepository) {
        this.heroRepository = heroRepository;
    }

    public @NotNull Optional<Hero> getById(@NotNull String heroId) {
        return this.heroRepository.getById(heroId);
    }

    public @NotNull Collection<Hero> getAllHeroes() {
        return ImmutableList.copyOf(this.heroRepository.getAll());
    }
}

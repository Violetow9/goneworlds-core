package com.goneworlds.core.daemon.hero;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;

@Singleton
public class HeroService {
    private final HeroRepository heroRepository;

    @Inject
    public HeroService(HeroRepository heroRepository) {
        this.heroRepository = heroRepository;
    }

    public @NotNull Optional<Hero> findById(@NotNull String id) {
        return this.heroRepository.findById(id);
    }

    public @NotNull List<Hero> findAll() {
        return this.heroRepository.findAll();
    }
}

package com.goneworlds.core.daemon.hero;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;

public interface HeroRepository {
    @NotNull Optional<Hero> findBySlug(@NotNull String slug);

    @NotNull List<Hero> findAll();
}

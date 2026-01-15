package com.goneworlds.core.daemon.hero;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;

public interface HeroRepository {

    @NotNull Optional<Hero> findById(@NotNull String id);

    @NotNull List<Hero> findAll();
}

package com.goneworlds.core.agora.hero;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;

/**
 * Created by Violetow9 on 06/01/2025
 */

public interface HeroRepository {
    @NotNull List<Hero> getAll();

    @NotNull Optional<Hero> getById(@NotNull String heroId);

    void save(@NotNull Hero hero);

    void delete(@NotNull String heroId);
}

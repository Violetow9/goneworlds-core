package com.goneworlds.core.daemon.ability;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;

public interface AbilityRepository {

    @NotNull Optional<Ability> findById(@NotNull String id);

    @NotNull List<Ability> findAll();
}

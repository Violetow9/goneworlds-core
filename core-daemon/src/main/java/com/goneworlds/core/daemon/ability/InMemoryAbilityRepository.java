package com.goneworlds.core.daemon.ability;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Singleton
public class InMemoryAbilityRepository implements AbilityRepository {
    private final Map<String, Ability> abilities;

    @Inject
    public InMemoryAbilityRepository(AbilityConfig abilityConfig) {
        this.abilities = abilityConfig.abilities()
                .stream()
                .collect(Collectors.toMap(Ability::id, Function.identity()));
    }

    @Override
    public @NotNull Optional<Ability> findById(@NotNull String id) {
        return Optional.ofNullable(this.abilities.get(id));
    }

    @Override
    public @NotNull List<Ability> findAll() {
        return List.copyOf(this.abilities.values());
    }
}

package com.goneworlds.core.daemon.kit;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Singleton
public class InMemoryKitRepository implements KitRepository {
    private final Kit baseKit;
    private final Kit reviveKit;
    private final Map<String, Kit> heroKits;

    @Inject
    public InMemoryKitRepository(KitConfig kitConfig) {
        this.baseKit = kitConfig.baseKit();
        this.reviveKit = kitConfig.reviveKit();
        this.heroKits = kitConfig.heroKits()
                .stream()
                .collect(Collectors.toMap(Kit::id, Function.identity()));
    }

    @Override
    public @NotNull Optional<Kit> findById(@NotNull String id) {
        return Optional.ofNullable(this.heroKits.get(id));
    }

    @Override
    public @NotNull Optional<Kit> getBaseKit() {
        return Optional.ofNullable(this.baseKit);
    }

    @Override
    public @NotNull Optional<Kit> getReviveKit() {
        return Optional.ofNullable(this.reviveKit);
    }
}

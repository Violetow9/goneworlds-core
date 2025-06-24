package com.goneworlds.core.daemon.phase.running.resource;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Created by Violetow9 on 27/01/2025
 */

@RequiredArgsConstructor
public class InMemoryResourceDropRepository implements ResourceDropRepository {
    private final Map<ResourceType, Set<ResourceDrop>> drops;

    @Override
    public @NotNull Set<Map.Entry<ResourceType, Set<ResourceDrop>>> getAll() {
        return this.drops.entrySet();
    }

    @Override
    public @NotNull Optional<Set<ResourceDrop>> getDropsByResourceType(@NotNull ResourceType resourceType) {
        return Optional.ofNullable(this.drops.get(resourceType));
    }
}

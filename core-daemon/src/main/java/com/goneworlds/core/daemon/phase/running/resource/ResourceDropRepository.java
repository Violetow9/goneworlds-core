package com.goneworlds.core.daemon.phase.running.resource;

import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Created by Violetow9 on 27/01/2025
 */

public interface ResourceDropRepository {
    @NotNull Set<Map.Entry<ResourceType, Set<ResourceDrop>>> getAll();

    @NotNull Optional<Set<ResourceDrop>> getDropsByResourceType(@NotNull ResourceType resourceType);
}

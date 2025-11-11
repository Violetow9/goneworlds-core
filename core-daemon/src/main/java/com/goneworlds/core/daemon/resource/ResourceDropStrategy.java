package com.goneworlds.core.daemon.resource;

import org.jetbrains.annotations.NotNull;

import java.util.Set;

/**
 * Created by Violetow9 on 27/01/2025
 */

public interface ResourceDropStrategy {
    @NotNull ResourceDropOutput dropResources(
            @NotNull ResourceType resourceType,
            @NotNull Set<ResourceDrop> resourceDrops
    );
}

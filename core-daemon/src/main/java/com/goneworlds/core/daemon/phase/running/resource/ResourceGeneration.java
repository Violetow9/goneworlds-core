package com.goneworlds.core.daemon.phase.running.resource;

import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * Created by Violetow9 on 22/01/2025
 */

public record ResourceGeneration(@NotNull Map<ResourcePosition, ResourceType> resources) {
}

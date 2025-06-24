package com.goneworlds.core.daemon.phase.running.resource;

import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by Violetow9 on 22/01/2025
 */

public class ResourcePercentageAssigner {

    public @NotNull Map<ResourcePosition, ResourceType> assignPercentage(
            @NotNull List<ResourcePosition> positions,
            @NotNull List<ResourcePercentageConfig> percentageConfigs
    ) {
        Map<ResourcePosition, ResourceType> assignedResources = new HashMap<>();
        int totalPositions = positions.size();

        for (ResourcePercentageConfig percentageConfig : percentageConfigs) {
            ResourceType resourceType = percentageConfig.type();
            int resourceCount = (int) Math.round(totalPositions * percentageConfig.percentage());

            for (int i = 0; i < resourceCount && !positions.isEmpty(); i++) {
                assignedResources.put(positions.removeFirst(), resourceType);
            }
        }

        return assignedResources;
    }
}

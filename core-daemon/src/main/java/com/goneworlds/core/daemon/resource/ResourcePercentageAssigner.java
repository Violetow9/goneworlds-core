package com.goneworlds.core.daemon.resource;

import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by Violetow9 on 22/01/2025
 */

public class ResourcePercentageAssigner {
    private static final Logger LOGGER = LoggerFactory.getLogger(ResourcePercentageAssigner.class);

    public @NotNull Map<ResourcePosition, ResourceType> assignPercentage(
            @NotNull List<ResourcePosition> positions,
            @NotNull List<ResourcePercentageConfig> percentageConfigs
    ) {
        Map<ResourcePosition, ResourceType> assignedResources = new HashMap<>();
        int totalPositions = positions.size();

        // Validate total percentage
        double totalPercentage = percentageConfigs.stream()
                .mapToDouble(ResourcePercentageConfig::percentage)
                .sum();

        if (totalPercentage > 1.0) {
            LOGGER.warn("Total resource percentages ({}) exceed 100%. Some resource types may not be assigned.",
                    String.format("%.1f%%", totalPercentage * 100));
        }

        for (ResourcePercentageConfig percentageConfig : percentageConfigs) {
            if (positions.isEmpty()) {
                LOGGER.warn("No positions remaining for resource type {}", percentageConfig.type());
                break;
            }

            ResourceType resourceType = percentageConfig.type();
            int resourceCount = (int) Math.round(totalPositions * percentageConfig.percentage());

            int actuallyAssigned = 0;
            for (int i = 0; i < resourceCount && !positions.isEmpty(); i++) {
                assignedResources.put(positions.removeFirst(), resourceType);
                actuallyAssigned++;
            }

            LOGGER.debug("Assigned {} {} resources (requested: {})",
                    actuallyAssigned, resourceType, resourceCount);
        }

        if (!positions.isEmpty()) {
            LOGGER.info("{} positions were not assigned any resource type", positions.size());
        }

        return assignedResources;
    }
}

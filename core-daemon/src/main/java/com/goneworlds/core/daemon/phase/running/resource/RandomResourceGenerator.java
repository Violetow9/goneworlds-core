package com.goneworlds.core.daemon.phase.running.resource;

import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

/**
 * Created by Violetow9 on 22/01/2025
 */

public class RandomResourceGenerator implements ResourceGenerator {
    private static final Logger LOGGER = LoggerFactory.getLogger(RandomResourceGenerator.class);

    private final Random random;
    private final ResourcePercentageAssigner resourcePercentageAssigner;

    @Inject
    public RandomResourceGenerator(Random random,
                                   ResourcePercentageAssigner resourcePercentageAssigner) {
        this.random = random;
        this.resourcePercentageAssigner = resourcePercentageAssigner;
    }

    @Override
    public @NotNull ResourceGeneration generateResources(@NotNull ResourceGenerationConfig config) {
        Map<ResourcePosition, ResourceType> resources = new HashMap<>();

        for (ResourceCityConfig cityResource : config.cityResources()) {
            String name = cityResource.name();
            List<ResourcePosition> positions = new ArrayList<>(cityResource.positions());
            Collections.shuffle(positions, this.random);

            LOGGER.info("Assigning {} resources for city {}", positions.size(), name);

            Map<ResourcePosition, ResourceType> assignedResources = this.resourcePercentageAssigner.assignPercentage(positions, config.percentages());
            assignedResources.forEach((resourcePosition, type) -> LOGGER.info("Assigned resource {} at position {}", type, resourcePosition));

            resources.putAll(assignedResources);
        }

        List<ResourcePosition> globalResources = new ArrayList<>(config.globalResources());
        Collections.shuffle(globalResources, this.random);

        LOGGER.info("Assigning {} global resources", globalResources.size());

        Map<ResourcePosition, ResourceType> assignedGlobalResources = this.resourcePercentageAssigner.assignPercentage(globalResources, config.percentages());
        assignedGlobalResources.forEach((resourcePosition, type) -> LOGGER.info("Assigned resource {} at position {}", type, resourcePosition));

        resources.putAll(assignedGlobalResources);

        return new ResourceGeneration(resources);
    }
}

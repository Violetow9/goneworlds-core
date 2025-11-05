package com.goneworlds.core.daemon.resource;

import com.google.inject.Inject;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.Set;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class ResourceDropService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ResourceDropService.class);

    private final ResourceDropRepository resourceDropRepository;
    private final ResourceDropStrategy resourceDropStrategy;

    @Inject
    public ResourceDropService(
            ResourceDropRepository resourceDropRepository,
            ResourceDropStrategy resourceDropStrategy
    ) {
        this.resourceDropRepository = resourceDropRepository;
        this.resourceDropStrategy = resourceDropStrategy;
    }

    public boolean isDropableResource(@NotNull Material material) {
        return this.resourceDropRepository.getAll().stream()
                .anyMatch(entry ->
                        entry.getKey().getMaterial() == material
                );
    }

    public void handleDropResource(@NotNull Location location, @NotNull ResourceType resourceType) {
        LOGGER.info("Dropping resource {} at position {}", resourceType, location);
        World world = location.getWorld();

        Set<ResourceDrop> resourceDrops = this.resourceDropRepository.getDropsByResourceType(resourceType).orElse(null);
        if (resourceDrops == null || resourceDrops.isEmpty()) {
            LOGGER.info("No drops found for resource {}", resourceType);
            return;
        }

        ResourceDropOutput output = this.resourceDropStrategy.dropResources(resourceType, resourceDrops);
        for (Map.Entry<ItemStack, Integer> entry : output.drops().entrySet()) {
            LOGGER.info("Dropping {} items of {}", entry.getValue(), entry.getKey());

            ItemStack itemToDrop = entry.getKey().clone();
            itemToDrop.setAmount(entry.getValue());

            world.dropItemNaturally(location, itemToDrop);
        }
    }
}

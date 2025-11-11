package com.goneworlds.core.daemon.resource;

import lombok.RequiredArgsConstructor;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/**
 * Created by Violetow9 on 27/01/2025
 */

@RequiredArgsConstructor
public class RandomResourceDropStrategy implements ResourceDropStrategy {
    private final Random random;

    @Override
    public @NotNull ResourceDropOutput dropResources(
            @NotNull ResourceType resourceType,
            @NotNull Set<ResourceDrop> resourceDrops
    ) {
        Map<ItemStack, Integer> output = new HashMap<>();

        for (ResourceDrop drop : resourceDrops) {
            ResourceDropRate dropRate = drop.dropRate();
            int randomRateValue = this.random.nextInt(dropRate.minRate(), dropRate.maxRate());
            output.put(drop.itemStack(), randomRateValue);
        }

        return new ResourceDropOutput(output);
    }
}

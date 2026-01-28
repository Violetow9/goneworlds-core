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
            int randomRateValue;
            if (dropRate.minRate() >= dropRate.maxRate()) {
                // When min >= max, use min value (handles min == max case)
                randomRateValue = dropRate.minRate();
            } else {
                // maxRate + 1 to make it inclusive (nextInt bound is exclusive)
                randomRateValue = this.random.nextInt(dropRate.minRate(), dropRate.maxRate() + 1);
            }

            if (randomRateValue > 0) {
                output.put(drop.itemStack(), randomRateValue);
            }
        }

        return new ResourceDropOutput(output);
    }
}

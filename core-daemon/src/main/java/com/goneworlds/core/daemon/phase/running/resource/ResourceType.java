package com.goneworlds.core.daemon.phase.running.resource;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.Material;

/**
 * Created by Violetow9 on 22/01/2025
 */

@RequiredArgsConstructor
@Getter
public enum ResourceType {
    IRON(Material.IRON_ORE, 0),
    GOLD(Material.GOLD_ORE, 0),
    COPPER(Material.COPPER_ORE, 0),
    NETHER_GOLD(Material.NETHER_GOLD_ORE, 0),
    DIAMOND(Material.DIAMOND_ORE, 1),
    AMETHYST(Material.AMETHYST_BLOCK, 1),
    OBSIDIAN(Material.OBSIDIAN, 1),
    NETHERITE(Material.NETHERITE_BLOCK, 1);

    private final Material material;
    private final int miningResistance;
}

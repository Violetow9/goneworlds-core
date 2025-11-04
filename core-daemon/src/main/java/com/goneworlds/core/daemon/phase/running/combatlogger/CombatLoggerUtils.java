package com.goneworlds.core.daemon.phase.running.combatlogger;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Created by Violetow9 on 11/4/25
 */

public class CombatLoggerUtils {

    public static @NotNull List<ItemStack> getDropContents(@NotNull CombatLogger combatLogger) {
        List<ItemStack> contents = new ArrayList<>(Arrays.stream(combatLogger.data().inventory())
                .filter(itemStack -> itemStack != null && itemStack.getType().isItem())
                .toList());

        CombatLoggerEntity entity = combatLogger.entity();
        if (entity.getHelmet() != null) {
            contents.add(entity.getHelmet());
        }

        if (entity.getChestplate() != null) {
            contents.add(entity.getChestplate());
        }

        if (entity.getLeggings() != null) {
            contents.add(entity.getLeggings());
        }

        if (entity.getBoots() != null) {
            contents.add(entity.getBoots());
        }

        return contents;
    }
}

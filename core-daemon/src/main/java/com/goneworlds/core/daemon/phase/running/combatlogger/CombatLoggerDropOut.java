package com.goneworlds.core.daemon.phase.running.combatlogger;

import com.goneworlds.core.daemon.phase.running.dropout.DropOut;
import com.goneworlds.core.daemon.world.WorldPosition;
import lombok.RequiredArgsConstructor;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Created by Violetow9 on 31/01/2025
 */

@RequiredArgsConstructor
public class CombatLoggerDropOut implements DropOut {
    private final CombatLogger combatLogger;

    @Override
    public @NotNull WorldPosition getPosition() {
        return WorldPosition.fromLocation(this.combatLogger.entity().getLocation());
    }

    @Override
    public @NotNull List<@NotNull ItemStack> getContents() {
        List<ItemStack> contents = new ArrayList<>(Arrays.stream(this.combatLogger.data().inventory())
                .filter(itemStack -> itemStack != null && itemStack.getType().isItem())
                .toList());
        CombatLoggerEntity entity = this.combatLogger.entity();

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

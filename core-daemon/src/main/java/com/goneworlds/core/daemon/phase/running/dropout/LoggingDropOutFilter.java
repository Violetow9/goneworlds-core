package com.goneworlds.core.daemon.phase.running.dropout;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 16/02/2025
 */

public class LoggingDropOutFilter implements DropOutFilter {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingDropOutFilter.class);

    @Override
    public boolean shouldDropOut(@NotNull ItemStack itemStack) {
        LOGGER.info("Checking if item should drop out: {}", itemStack);
        return true;
    }
}

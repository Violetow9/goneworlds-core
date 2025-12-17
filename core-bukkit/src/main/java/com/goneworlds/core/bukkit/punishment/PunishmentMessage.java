package com.goneworlds.core.bukkit.punishment;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/17/25
 */

public interface PunishmentMessage {
    @NotNull Component getMessage(@NotNull Player player);
}

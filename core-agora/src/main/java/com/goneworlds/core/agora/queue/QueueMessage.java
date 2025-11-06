package com.goneworlds.core.agora.queue;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/7/25
 */

public interface QueueMessage {
    @NotNull Component getMessage(@NotNull Player player);
}

package com.goneworlds.core.agora.queue;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/7/25
 */

public class QueueInternalErrorMessage implements QueueMessage {
    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("An internal error occurred. Please try again later.", NamedTextColor.RED);
    }
}

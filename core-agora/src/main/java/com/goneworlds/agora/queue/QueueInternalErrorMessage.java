package com.goneworlds.agora.queue;

import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/7/25
 */

@Singleton
public class QueueInternalErrorMessage implements QueueMessage {
    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("An internal error occurred. Please try again later.", NamedTextColor.RED);
    }
}

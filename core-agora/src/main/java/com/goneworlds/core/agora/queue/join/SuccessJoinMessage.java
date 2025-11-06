package com.goneworlds.core.agora.queue.join;

import com.goneworlds.core.agora.queue.QueueMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 10/10/25
 */

@RequiredArgsConstructor
public class SuccessJoinMessage implements QueueMessage {

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return text("You are now in queue!", NamedTextColor.GREEN);
    }
}

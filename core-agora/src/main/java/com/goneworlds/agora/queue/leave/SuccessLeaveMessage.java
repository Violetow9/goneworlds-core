package com.goneworlds.agora.queue.leave;

import com.goneworlds.agora.queue.QueueMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 10/10/25
 */

@RequiredArgsConstructor
public class SuccessLeaveMessage implements QueueMessage {
    private final UUID leaverId;
    private final String leaverName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        if (this.leaverId.equals(player.getUniqueId())) {
            return text("You have left the queue!", NamedTextColor.RED);
        }

        return text(this.leaverName, NamedTextColor.YELLOW)
                .appendSpace()
                .append(text("has left the queue!", NamedTextColor.RED));
    }
}

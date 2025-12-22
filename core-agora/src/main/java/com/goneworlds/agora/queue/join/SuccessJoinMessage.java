package com.goneworlds.agora.queue.join;

import com.goneworlds.agora.queue.QueueEntry;
import com.goneworlds.agora.queue.QueueMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 10/10/25
 */

@RequiredArgsConstructor
public class SuccessJoinMessage implements QueueMessage {
    private final QueueEntry entry;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        TextComponent message = text("You have successfully joined the queue", NamedTextColor.GREEN)
                .appendSpace()
                .append(text("with:", NamedTextColor.GREEN))
                .appendSpace();

        for (QueueEntry.Member member : this.entry.members()) {
            message = message.append(text(member.name(), NamedTextColor.YELLOW)).appendSpace();
        }

        return message;
    }
}

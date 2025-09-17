package com.goneworlds.core.bukkit.group.info;

import com.goneworlds.core.bukkit.group.Group;
import com.goneworlds.core.bukkit.group.GroupMember;
import com.goneworlds.core.bukkit.group.GroupMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 17/09/2025
 */

@RequiredArgsConstructor
public class GroupInfoMessage implements GroupMessage {
    private final Group group;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        TextComponent message = Component.text("Group Info:", NamedTextColor.GREEN)
                .appendNewline()
                .appendSpace()
                .append(Component.text("-", NamedTextColor.GRAY))
                .appendSpace()
                .append(Component.text("Leader:", NamedTextColor.WHITE))
                .appendSpace().append(Component.text(this.group.leader().name(), NamedTextColor.GREEN))
                .appendNewline()
                .appendSpace()
                .append(Component.text("-", NamedTextColor.GRAY))
                .appendSpace()
                .append(Component.text("Members:", NamedTextColor.WHITE))
                .appendSpace()
                .append(Component.text(this.group.members().size(), NamedTextColor.GREEN))
                .appendNewline();

        for (GroupMember member : this.group.members().values()) {
            message = message.append(Component.text(member.name(), NamedTextColor.YELLOW)).appendNewline();
        }

        return message;
    }
}

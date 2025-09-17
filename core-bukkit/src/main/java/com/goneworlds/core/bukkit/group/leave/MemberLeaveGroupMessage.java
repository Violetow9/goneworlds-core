package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 17/09/2025
 */

@RequiredArgsConstructor
public class MemberLeaveGroupMessage implements GroupMessage {
    private final String memberName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text(this.memberName, NamedTextColor.RED)
                .appendSpace()
                .append(Component.text("left the group.", NamedTextColor.RED));
    }
}

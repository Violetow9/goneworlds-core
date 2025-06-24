package com.goneworlds.core.bukkit.group.join;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class DefaultGroupJoinService implements GroupJoinService {
    private final GroupMessageSender groupMessageSender;

    @Inject
    public DefaultGroupJoinService(GroupMessageSender groupMessageSender) {
        this.groupMessageSender = groupMessageSender;
    }

    @Override
    public void join(@NotNull Player player, @NotNull String groupMemberName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(groupMemberName);
        Preconditions.checkArgument(player.isConnected());

        this.groupMessageSender.sendGroupMessage(player, Component.text(groupMemberName, NamedTextColor.GREEN)
                .append(Component.space())
                .append(Component.text("joined", NamedTextColor.GREEN))
                .append(Component.space())
                .append(Component.text("the group.", NamedTextColor.WHITE))
        );
    }
}

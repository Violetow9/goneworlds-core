package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.GroupRepository;
import com.goneworlds.core.bukkit.group.NotInGroupMessage;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupLeaveService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupLeaveService.class);

    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;
    private final GroupLeaveStrategy groupLeaveStrategy;

    @Inject
    public GroupLeaveService(
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender,
            GroupLeaveStrategy groupLeaveStrategy
    ) {
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
        this.groupLeaveStrategy = groupLeaveStrategy;
    }

    public void leave(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();

        if (!this.groupRepository.isInGroup(playerId)) {
            this.groupMessageSender.sendGroupMessage(player, new NotInGroupMessage());
            return;
        }

        this.groupLeaveStrategy.leave(playerId)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenComplete((unused, throwable) -> {
                    if (throwable != null) {
                        LOGGER.error("An error occurred while trying to leave the group for player {}", playerId, throwable);
                    }
                });
    }

    public void groupMemberLeave(@NotNull Player receiver, @NotNull String groupMemberName) {
        Preconditions.checkNotNull(receiver);
        Preconditions.checkNotNull(groupMemberName);
        Preconditions.checkArgument(receiver.isConnected());

        this.groupMessageSender.sendGroupMessage(
                receiver,
                Component.text(groupMemberName, NamedTextColor.RED)
                        .append(Component.space())
                        .append(Component.text("left", NamedTextColor.RED))
                        .append(Component.space())
                        .append(Component.text("the group.", NamedTextColor.WHITE))
        );
    }
}

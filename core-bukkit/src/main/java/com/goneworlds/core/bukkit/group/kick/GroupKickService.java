package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.group.*;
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
 * Created by Violetow9 on 18/01/2025
 */

public class GroupKickService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupKickService.class);

    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;
    private final GroupKickStrategy groupKickStrategy;

    @Inject
    public GroupKickService(
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender,
            GroupKickStrategy groupKickStrategy
    ) {
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
        this.groupKickStrategy = groupKickStrategy;
    }

    public void playerKickMember(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();
        Group group = this.groupRepository.getByPlayerId(playerId).orElse(null);

        if (group == null) {
            this.groupMessageSender.sendGroupMessage(player, new NotInGroupMessage());
            return;
        }

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.groupMessageSender.sendGroupMessage(player, new CannotKickSelfGroupMessage());
            return;
        }

        if (!group.isMember(targetName.toLowerCase())) {
            this.groupMessageSender.sendGroupMessage(player, new TargetNotInGroupMessage(targetName));
            return;
        }

        if (!group.isLeader(playerId)) {
            this.groupMessageSender.sendGroupMessage(player, new NotLeaderGroupMessage());
            return;
        }

        this.groupKickStrategy.playerKickMember(playerId, targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenComplete((unused, throwable) -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while trying to kick member {} from the group for player {}",
                                targetName,
                                playerId,
                                throwable
                        );
                    }
                });
    }

    public void leaderKickMember(@NotNull Player player, @NotNull String leaderName, @NotNull String memberName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(leaderName);
        Preconditions.checkNotNull(memberName);
        Preconditions.checkArgument(player.isConnected());

        this.groupMessageSender.sendGroupMessage(player, Component.text(leaderName, NamedTextColor.RED)
                .append(Component.space())
                .append(Component.text("has", NamedTextColor.WHITE))
                .append(Component.space())
                .append(Component.text("kicked", NamedTextColor.RED))
                .append(Component.space())
                .append(Component.text(memberName, NamedTextColor.RED))
                .append(Component.space())
                .append(Component.text("from the group!", NamedTextColor.WHITE))
        );
    }
}

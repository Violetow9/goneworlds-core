package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.group.*;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupKickService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupKickService.class);

    private final PlayerAdapter playerAdapter;
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;
    private final Set<GroupKickObserver> groupKickObservers;

    @Inject
    public GroupKickService(
            PlayerAdapter playerAdapter,
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender,
            Set<GroupKickObserver> groupKickObservers
    ) {
        this.playerAdapter = playerAdapter;
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
        this.groupKickObservers = groupKickObservers;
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

        if (!group.isLeader(playerId)) {
            this.groupMessageSender.sendGroupMessage(player, new NotLeaderGroupMessage());
            return;
        }

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.groupMessageSender.sendGroupMessage(player, new CannotKickSelfGroupMessage());
            return;
        }

        GroupMember targetMember = group.getMember(targetName).orElse(null);

        if (targetMember == null) {
            this.groupMessageSender.sendGroupMessage(player, new TargetNotInGroupMessage(targetName));
            return;
        }

        group.removeMember(targetMember.id());

        for (GroupKickObserver kickObserver : this.groupKickObservers) {
            kickObserver.onKick(playerId, targetMember.id());
        }
    }

    public void leaderKickMember(@NotNull UUID playerId, @NotNull UUID kickedMemberId) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(kickedMemberId);

        Player player = this.playerAdapter.fromUuid(playerId)
                .orElseThrow(() -> new IllegalStateException("Player not found"));

        Group group = this.groupRepository.getByPlayerId(player.getUniqueId())
                .orElseThrow(() -> new IllegalStateException("Player is not in a group"));

        GroupMember kickedMember = group.getMember(kickedMemberId)
                .orElseThrow(() -> new IllegalStateException("Kicked member not found in group"));

        group.removeMember(kickedMemberId);

        this.groupMessageSender.sendGroupMessage(player, Component.text(group.leader().name(), NamedTextColor.RED)
                .appendSpace()
                .append(Component.text("has", NamedTextColor.WHITE))
                .appendSpace()
                .append(Component.text("kicked", NamedTextColor.RED))
                .appendSpace()
                .append(Component.text(kickedMember.name(), NamedTextColor.RED))
                .appendSpace()
                .append(Component.text("from the group!", NamedTextColor.WHITE))
        );
    }
}

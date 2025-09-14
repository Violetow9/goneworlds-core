package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.*;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupLeaveService {
    private final PlayerAdapter playerAdapter;
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;
    private final Set<GroupLeaveObserver> groupLeaveObservers;

    @Inject
    public GroupLeaveService(
            PlayerAdapter playerAdapter,
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender,
            Set<GroupLeaveObserver> groupLeaveObservers
    ) {
        this.playerAdapter = playerAdapter;
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
        this.groupLeaveObservers = groupLeaveObservers;
    }

    public void leave(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();

        if (!this.groupRepository.isInGroup(playerId)) {
            this.groupMessageSender.sendGroupMessage(player, new NotInGroupMessage());
            return;
        }

        this.groupRepository.delete(playerId);

        for (GroupLeaveObserver leaveObserver : this.groupLeaveObservers) {
            leaveObserver.onLeave(playerId);
        }
    }

    public void groupMemberLeave(@NotNull UUID playerId, @NotNull UUID leaverId) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(leaverId);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        Group group = this.groupRepository.getByPlayerId(playerId).orElseThrow();
        GroupMember leaverMember = group.getMember(leaverId).orElseThrow();
        
        this.groupMessageSender.sendGroupMessage(
                player,
                Component.text(leaverMember.name(), NamedTextColor.RED)
                        .append(Component.space())
                        .append(Component.text("left", NamedTextColor.RED))
                        .append(Component.space())
                        .append(Component.text("the group.", NamedTextColor.WHITE))
        );

        group.removeMember(leaverId);
    }
}

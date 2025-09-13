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

import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupLeaveService {
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;
    private final Set<GroupLeaveObserver> groupLeaveObservers;

    @Inject
    public GroupLeaveService(
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender,
            Set<GroupLeaveObserver> groupLeaveObservers
    ) {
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

    public void groupMemberLeave(@NotNull Player receiver, @NotNull String groupMemberName) {
        Preconditions.checkNotNull(receiver);
        Preconditions.checkNotNull(groupMemberName);
        Preconditions.checkArgument(receiver.isConnected());

        this.groupRepository.delete(receiver.getUniqueId());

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

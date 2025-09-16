package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.Group;
import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.GroupRepository;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/16/25
 */

public class TargetAlreadyInGroupInviteController implements GroupInviteController {
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public TargetAlreadyInGroupInviteController(
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender
    ) {
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
    }

    @Override
    public boolean canInvite(@NotNull Player player, @NotNull String targetName) {
        Group group = this.groupRepository.getByPlayerId(player.getUniqueId())
                .orElse(null);
        if (group != null && group.isMember(targetName)) {
            this.groupMessageSender.sendGroupMessage(player, new TargetAlreadyInGroupMessage());
            return false;
        }
        return true;
    }
}

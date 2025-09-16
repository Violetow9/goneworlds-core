package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/16/25
 */

public class PreventSelfGroupInviteController implements GroupInviteController {
    private final GroupMessageSender groupMessageSender;

    @Inject
    public PreventSelfGroupInviteController(GroupMessageSender groupMessageSender) {
        this.groupMessageSender = groupMessageSender;
    }

    @Override
    public boolean canInvite(@NotNull Player player, @NotNull String targetName) {
        boolean isSelf = player.getName().equalsIgnoreCase(targetName);
        if (isSelf) {
            this.groupMessageSender.sendGroupMessage(player, new CannotInviteSelfGroupMessage());
        }
        return !isSelf;
    }
}

package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupInviteCommandExecutor implements GroupCommandExecutor {
    private final GroupInviteService groupInviteService;

    @Inject
    public GroupInviteCommandExecutor(GroupInviteService groupInviteService) {
        this.groupInviteService = groupInviteService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length != 1) {
            sender.sendMessage(Component.text("Usage: /group invite <player>"));
            return false;
        }
        String targetName = arguments[0];
        this.groupInviteService.playerSendInvitation(sender, targetName);
        return true;
    }
}

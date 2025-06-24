package com.goneworlds.core.bukkit.group.invitation;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.bukkit.group.invitation.accept.GroupInvitationAcceptService;
import com.goneworlds.core.bukkit.group.invitation.decline.GroupInvitationDeclineService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationCommandExecutor implements GroupCommandExecutor {
    private final GroupInvitationAcceptService groupInvitationAcceptService;
    private final GroupInvitationDeclineService groupInvitationDeclineService;

    @Inject
    public GroupInvitationCommandExecutor(GroupInvitationAcceptService groupInvitationAcceptService,
                                          GroupInvitationDeclineService groupInvitationDeclineService) {
        this.groupInvitationAcceptService = groupInvitationAcceptService;
        this.groupInvitationDeclineService = groupInvitationDeclineService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length != 2) {
            sender.sendMessage("Usage: /group invitation <accept/decline> <player>");
            return false;
        }

        String action = arguments[0];
        String targetName = arguments[1];

        return switch (action) {
            case "accept" -> {
                this.groupInvitationAcceptService.acceptInvitation(sender, targetName);
                yield true;
            }
            case "decline" -> {
                this.groupInvitationDeclineService.declineInvitation(sender, targetName);
                yield true;
            }
            default -> {
                sender.sendMessage("Usage: /group invitation <accept/decline> <player>");
                yield false;
            }
        };
    }
}

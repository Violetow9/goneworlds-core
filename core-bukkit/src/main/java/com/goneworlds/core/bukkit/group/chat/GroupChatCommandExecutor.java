package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupChatCommandExecutor implements GroupCommandExecutor {
    private final GroupChatService groupChatService;

    @Inject
    public GroupChatCommandExecutor(GroupChatService groupChatService) {
        this.groupChatService = groupChatService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length == 0) {
            sender.sendMessage("Usage: /group chat <message>");
            return false;
        }
        String message = String.join(" ", arguments);
        this.groupChatService.playerChat(sender, message);
        return true;
    }
}

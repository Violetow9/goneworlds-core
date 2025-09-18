package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupChatCommandExecutor implements GroupCommandExecutor {
    private final PluginManager pluginManager;

    @Inject
    public GroupChatCommandExecutor(PluginManager pluginManager) {
        this.pluginManager = pluginManager;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length == 0) {
            sender.sendMessage("Usage: /group chat <message>");
            return false;
        }
        String message = String.join(" ", arguments);
        this.pluginManager.callEvent(new GroupChatEvent(sender, message));
        return true;
    }
}

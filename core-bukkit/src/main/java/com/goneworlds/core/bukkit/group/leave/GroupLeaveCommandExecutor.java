package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupLeaveCommandExecutor implements GroupCommandExecutor {
    private final PluginManager pluginManager;

    @Inject
    public GroupLeaveCommandExecutor(PluginManager pluginManager) {
        this.pluginManager = pluginManager;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        this.pluginManager.callEvent(new GroupLeaveEvent(sender));
        return true;
    }
}

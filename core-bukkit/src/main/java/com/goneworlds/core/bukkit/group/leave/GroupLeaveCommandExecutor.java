package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupLeaveCommandExecutor implements GroupCommandExecutor {
    private final GroupLeaveService groupLeaveService;

    @Inject
    public GroupLeaveCommandExecutor(GroupLeaveService groupLeaveService) {
        this.groupLeaveService = groupLeaveService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        this.groupLeaveService.leave(sender);
        return true;
    }
}

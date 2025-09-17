package com.goneworlds.core.bukkit.group.lead;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupLeadCommandExecutor implements GroupCommandExecutor {
    private final GroupLeadService groupLeadService;

    @Inject
    public GroupLeadCommandExecutor(GroupLeadService groupLeadService) {
        this.groupLeadService = groupLeadService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length != 1) {
            sender.sendMessage(Component.text("Usage: /group lead <player>"));
            return false;
        }
        String targetName = arguments[0];
        this.groupLeadService.transferLead(sender, targetName);
        return true;
    }
}

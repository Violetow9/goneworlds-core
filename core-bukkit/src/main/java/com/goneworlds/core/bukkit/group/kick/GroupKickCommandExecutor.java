package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupKickCommandExecutor implements GroupCommandExecutor {
    private final GroupKickService groupKickService;

    @Inject
    public GroupKickCommandExecutor(GroupKickService groupKickService) {
        this.groupKickService = groupKickService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length != 1) {
            sender.sendMessage(Component.text("Usage: /group kick <player>", NamedTextColor.RED));
            return false;
        }

        String targetName = arguments[0];
        this.groupKickService.playerKickMember(sender, targetName);
        return true;
    }
}

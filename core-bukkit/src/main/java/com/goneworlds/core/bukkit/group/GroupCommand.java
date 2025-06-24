package com.goneworlds.core.bukkit.group;

import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Map;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupCommand extends Command {
    private final Map<String, GroupCommandExecutor> groupCommandExecutorMap;

    @Inject
    public GroupCommand(Map<String, GroupCommandExecutor> groupCommandExecutorMap) {
        super("group");
        this.groupCommandExecutorMap = groupCommandExecutorMap;
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String commandLabel, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            return false;
        }
        if (args.length == 0) {
            player.sendMessage(Component.text("Usage: /group", NamedTextColor.RED)
                    .append(Component.space())
                    .append(Component.text(this.groupCommandExecutorMap.keySet()
                                    .stream()
                                    .reduce((first, second) -> first + ", " + second)
                                    .stream().findFirst().orElse(""),
                            NamedTextColor.YELLOW)));
            return false;
        }
        GroupCommandExecutor groupCommandExecutor = this.groupCommandExecutorMap.get(args[0]);
        if (groupCommandExecutor == null) {
            return false;
        }
        String[] groupArguments = Arrays.copyOfRange(args, 1, args.length);
        return groupCommandExecutor.execute(player, groupArguments);
    }
}

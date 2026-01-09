package com.goneworlds.core.bukkit.friend;

import com.google.inject.Inject;
import com.google.inject.Singleton;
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

@Singleton
public class FriendCommand extends Command {
    private final Map<String, FriendCommandExecutor> friendCommandExecutorMap;

    @Inject
    public FriendCommand(Map<String, FriendCommandExecutor> friendCommandExecutorMap) {
        super("friend");
        this.friendCommandExecutorMap = friendCommandExecutorMap;
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String commandLabel, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            return false;
        }
        if (args.length == 0) {
            player.sendMessage(Component.text("Usage: /friend", NamedTextColor.RED)
                    .appendSpace()
                    .append(Component.text(this.friendCommandExecutorMap.keySet()
                                    .stream()
                                    .reduce((first, second) -> first + ", " + second)
                                    .stream().findFirst().orElse(""),
                            NamedTextColor.YELLOW)));
            return false;
        }
        FriendCommandExecutor friendCommandExecutor = this.friendCommandExecutorMap.get(args[0]);
        if (friendCommandExecutor == null) {
            return false;
        }
        String[] arguments = Arrays.copyOfRange(args, 1, args.length);
        return friendCommandExecutor.execute(player, arguments);
    }
}

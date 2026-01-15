package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.inject.Inject;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.TimeUnit;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendListCommandExecutor implements FriendCommandExecutor {
    private final TaskService taskService;
    private final FriendMessageSender friendMessageSender;
    private final FriendListService friendListService;

    @Inject
    public FriendListCommandExecutor(
            TaskService taskService,
            FriendMessageSender friendMessageSender,
            FriendListService friendListService
    ) {
        this.taskService = taskService;
        this.friendMessageSender = friendMessageSender;
        this.friendListService = friendListService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        this.friendListService.listFriends(sender)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((friends, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        sender.sendMessage(text("An error occurred while retrieving your friend list.", NamedTextColor.RED));
                        return;
                    }

                    this.friendMessageSender.sendFriendMessage(sender, new FriendListMessage(friends));
                }).execute());
        return true;
    }
}

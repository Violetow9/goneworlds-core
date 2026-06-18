package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.TimeUnit;

import static net.kyori.adventure.text.Component.text;

@Singleton
public class FriendRemoveService {
    private final TaskService taskService;
    private final FriendMessageSender friendMessageSender;
    private final FriendRemoveStrategy friendRemoveStrategy;

    @Inject
    public FriendRemoveService(
            TaskService taskService,
            FriendMessageSender friendMessageSender,
            FriendRemoveStrategy friendRemoveStrategy
    ) {
        this.taskService = taskService;
        this.friendMessageSender = friendMessageSender;
        this.friendRemoveStrategy = friendRemoveStrategy;
    }

    public void removeFriend(@NotNull Player player, @NotNull String targetName) {
        this.friendRemoveStrategy.removeFriend(player.getUniqueId(), targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((friendMessage, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        player.sendMessage(text("An error occurred while trying to remove your friend.", NamedTextColor.RED));
                        return;
                    }

                    this.friendMessageSender.sendFriendMessage(player, friendMessage);
                }).execute());
    }

    public void friendRemoved(@NotNull Player player, @NotNull String friendName) {
        this.friendMessageSender.sendFriendMessage(
                player,
                new FriendRemovedMessage(friendName)
        );
    }
}

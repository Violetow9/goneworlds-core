package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupChatService {
    private final TaskService taskService;
    private final GroupMessageSender groupMessageSender;
    private final GroupChatStrategy groupChatStrategy;

    @Inject
    public GroupChatService(
            TaskService taskService,
            GroupMessageSender groupMessageSender,
            GroupChatStrategy groupChatStrategy
    ) {
        this.taskService = taskService;
        this.groupMessageSender = groupMessageSender;
        this.groupChatStrategy = groupChatStrategy;
    }

    public void playerChat(
            @NotNull Player sender,
            @NotNull String message
    ) {
        Preconditions.checkNotNull(sender);
        Preconditions.checkNotNull(message);
        Preconditions.checkArgument(sender.isConnected());

        UUID senderId = sender.getUniqueId();
        CompletableFuture.supplyAsync(() -> this.groupChatStrategy.playerChat(senderId, message))
                .thenAccept(result -> this.taskService.newSyncTask(() -> {
                    if (!sender.isConnected()) {
                        return;
                    }
                    if (result == GroupChatResult.NOT_IN_GROUP) {
                        this.groupMessageSender.sendGroupMessage(sender, Component.text("You are not in a group.", NamedTextColor.RED));
                    }
                }).execute())
                .exceptionally(throwable -> {
                    this.taskService.newSyncTask(() -> {
                        if (!sender.isConnected()) {
                            return;
                        }
                        sender.sendMessage(Component.text("An error occurred while sending the group chat message.", NamedTextColor.RED)
                                .append(Component.text(throwable.getMessage(), NamedTextColor.RED)));
                    }).execute();
                    return null;
                });
    }

    public void groupMemberChat(
            @NotNull Player player,
            @NotNull String memberName,
            @NotNull String message
    ) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(memberName);
        Preconditions.checkNotNull(message);
        Preconditions.checkArgument(player.isConnected());

        this.groupMessageSender.sendGroupMessage(
                player,
                Component.text(memberName, NamedTextColor.GREEN)
                        .append(Component.text(":", NamedTextColor.WHITE))
                        .appendSpace()
                        .append(Component.text(message, NamedTextColor.WHITE))
        );
    }
}

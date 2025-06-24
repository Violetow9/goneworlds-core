package com.goneworlds.core.bukkit.group.leave;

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

public class DefaultGroupLeaveService implements GroupLeaveService {
    private final TaskService taskService;
    private final GroupMessageSender groupMessageSender;
    private final GroupLeaveStrategy groupLeaveStrategy;

    @Inject
    public DefaultGroupLeaveService(TaskService taskService,
                                    GroupMessageSender groupMessageSender,
                                    GroupLeaveStrategy groupLeaveStrategy) {
        this.taskService = taskService;
        this.groupMessageSender = groupMessageSender;
        this.groupLeaveStrategy = groupLeaveStrategy;
    }

    @Override
    public void leave(@NotNull Player sender) {
        Preconditions.checkNotNull(sender);
        Preconditions.checkArgument(sender.isConnected());

        UUID playerId = sender.getUniqueId();
        CompletableFuture.supplyAsync(() -> this.groupLeaveStrategy.leave(playerId))
                .thenAccept(result -> this.taskService.newSyncTask(() -> {
                    if (!sender.isConnected()) {
                        return;
                    }
                    if (result == GroupLeaveResult.NOT_IN_GROUP) {
                        this.groupMessageSender.sendGroupMessage(sender, Component.text("You are not in a group", NamedTextColor.RED));
                    }
                }).execute())
                .exceptionally(throwable -> {
                    this.taskService.newSyncTask(() -> {
                        if (!sender.isConnected()) {
                            return;
                        }
                        sender.sendMessage(Component.text("An error occurred while leaving the group.", NamedTextColor.RED)
                                .append(Component.space())
                                .append(Component.text(throwable.getMessage(), NamedTextColor.RED)));
                    }).execute();
                    return null;
                });
    }

    @Override
    public void groupMemberLeave(@NotNull Player receiver, @NotNull String groupMemberName) {
        Preconditions.checkNotNull(receiver);
        Preconditions.checkNotNull(groupMemberName);
        Preconditions.checkArgument(receiver.isConnected());

        this.groupMessageSender.sendGroupMessage(receiver, Component.text(groupMemberName, NamedTextColor.RED)
                .append(Component.space())
                .append(Component.text("left", NamedTextColor.RED))
                .append(Component.space())
                .append(Component.text("the group.", NamedTextColor.WHITE))
        );
    }
}

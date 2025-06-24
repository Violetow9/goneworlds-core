package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class DefaultGroupKickService implements GroupKickService {
    private final TaskService taskService;
    private final GroupMessageSender groupMessageSender;
    private final GroupKickStrategy groupKickStrategy;

    @Inject
    public DefaultGroupKickService(TaskService taskService,
                                   GroupMessageSender groupMessageSender,
                                   GroupKickStrategy groupKickStrategy) {
        this.taskService = taskService;
        this.groupMessageSender = groupMessageSender;
        this.groupKickStrategy = groupKickStrategy;
    }

    @Override
    public void playerKickMember(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.groupMessageSender.sendGroupMessage(player, Component.text("You cannot kick yourself from the group!", NamedTextColor.RED));
            return;
        }

        this.groupKickStrategy.playerKickMember(player.getUniqueId(), targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .thenAccept(result -> this.taskService.newSyncTask(() -> {
                    if (result == GroupKickResult.TARGET_NOT_IN_GROUP) {
                        this.groupMessageSender.sendGroupMessage(player, Component.text("Player is not in the group!", NamedTextColor.RED));
                        return;
                    }

                    if (result == GroupKickResult.TARGET_NOT_FOUND) {
                        this.groupMessageSender.sendGroupMessage(player, Component.text("Player not found!", NamedTextColor.RED));
                        return;
                    }

                    if (result == GroupKickResult.NOT_LEADER) {
                        this.groupMessageSender.sendGroupMessage(player, Component.text("You are not the leader of the group!", NamedTextColor.RED));
                    }
                }).execute())
                .exceptionally(throwable -> {
                    this.taskService.newSyncTask(() -> player.sendMessage(Component.text("An error occurred while kicking the player:", NamedTextColor.RED)
                            .append(Component.space())
                            .append(Component.text(throwable.getMessage(), NamedTextColor.RED))
                    )).execute();
                    return null;
                });
    }

    @Override
    public void leaderKickMember(@NotNull Player player, @NotNull String leaderName, @NotNull String memberName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(leaderName);
        Preconditions.checkNotNull(memberName);
        Preconditions.checkArgument(player.isConnected());

        this.groupMessageSender.sendGroupMessage(player, Component.text(leaderName, NamedTextColor.RED)
                .append(Component.space())
                .append(Component.text("has", NamedTextColor.WHITE))
                .append(Component.space())
                .append(Component.text("kicked", NamedTextColor.RED))
                .append(Component.space())
                .append(Component.text(memberName, NamedTextColor.RED))
                .append(Component.space())
                .append(Component.text("from the group!", NamedTextColor.WHITE))
        );
    }
}

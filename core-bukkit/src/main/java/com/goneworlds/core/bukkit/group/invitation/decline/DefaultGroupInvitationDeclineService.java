package com.goneworlds.core.bukkit.group.invitation.decline;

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

public class DefaultGroupInvitationDeclineService implements GroupInvitationDeclineService {
    private final TaskService taskService;
    private final GroupMessageSender groupMessageSender;
    private final GroupInvitationDeclineStrategy groupInvitationDeclineStrategy;

    @Inject
    public DefaultGroupInvitationDeclineService(TaskService taskService,
                                                GroupMessageSender groupMessageSender,
                                                GroupInvitationDeclineStrategy groupInvitationDeclineStrategy) {
        this.taskService = taskService;
        this.groupMessageSender = groupMessageSender;
        this.groupInvitationDeclineStrategy = groupInvitationDeclineStrategy;
    }

    @Override
    public void declineInvitation(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.groupMessageSender.sendGroupMessage(player, Component.text("You cannot decline an invitation from yourself!", NamedTextColor.RED));
            return;
        }

        this.groupInvitationDeclineStrategy.declineInvitation(player.getUniqueId(), targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .thenAccept(result -> this.taskService.newSyncTask(() -> {
                    if (!player.isConnected()) {
                        return;
                    }

                    if (result == GroupInvitationDeclineResult.NOT_INVITED) {
                        this.groupMessageSender.sendGroupMessage(player, Component.text("You have not been invited to a group", NamedTextColor.RED));
                        return;
                    }

                    if (result == GroupInvitationDeclineResult.TARGET_NOT_FOUND) {
                        this.groupMessageSender.sendGroupMessage(player, Component.text("Could not find player with name", NamedTextColor.WHITE)
                                .append(Component.space())
                                .append(Component.text(targetName, NamedTextColor.RED)));
                    }
                }).execute())
                .exceptionally(throwable -> {
                    this.taskService.newSyncTask(() -> {
                        if (!player.isConnected()) {
                            return;
                        }
                        player.sendMessage(Component.text("Failed to decline group invitation:", NamedTextColor.RED)
                                .append(Component.space())
                                .append(Component.text(throwable.getMessage(), NamedTextColor.GRAY)));
                    }).execute();
                    return null;
                });
    }
}

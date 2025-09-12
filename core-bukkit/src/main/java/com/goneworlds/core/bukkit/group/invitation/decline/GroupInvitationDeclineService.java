package com.goneworlds.core.bukkit.group.invitation.decline;

import com.goneworlds.core.bukkit.group.CannotDoThatGroupMessage;
import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.NotInvitedInGroupMessage;
import com.goneworlds.core.bukkit.group.TargetNotFoundGroupMessage;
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

public class GroupInvitationDeclineService {
    private final TaskService taskService;
    private final GroupMessageSender groupMessageSender;
    private final GroupInvitationDeclineStrategy groupInvitationDeclineStrategy;

    @Inject
    public GroupInvitationDeclineService(
            TaskService taskService,
            GroupMessageSender groupMessageSender,
            GroupInvitationDeclineStrategy groupInvitationDeclineStrategy
    ) {
        this.taskService = taskService;
        this.groupMessageSender = groupMessageSender;
        this.groupInvitationDeclineStrategy = groupInvitationDeclineStrategy;
    }

    public void declineInvitation(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.groupMessageSender.sendGroupMessage(player, new CannotDoThatGroupMessage());
            return;
        }

        this.groupInvitationDeclineStrategy.declineInvitation(player.getUniqueId(), targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .thenAccept(result -> taskService.newSyncTask(() -> {
                    if (!player.isConnected()) {
                        return;
                    }

                    if (result == GroupInvitationDeclineResult.NOT_INVITED) {
                        this.groupMessageSender.sendGroupMessage(player, new NotInvitedInGroupMessage());
                        return;
                    }

                    if (result == GroupInvitationDeclineResult.TARGET_NOT_FOUND) {
                        this.groupMessageSender.sendGroupMessage(player, new TargetNotFoundGroupMessage());
                    }
                }).execute())
                .exceptionally(throwable -> {
                    taskService.newSyncTask(() -> {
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

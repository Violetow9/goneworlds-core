package com.goneworlds.core.bukkit.group.invitation.accept;

import com.goneworlds.core.bukkit.group.*;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationAcceptService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupInvitationAcceptService.class);

    private final TaskService taskService;
    private final GroupMessageSender groupMessageSender;
    private final GroupInvitationAcceptStrategy groupInvitationAcceptStrategy;

    @Inject
    public GroupInvitationAcceptService(
            TaskService taskService,
            GroupMessageSender groupMessageSender,
            GroupInvitationAcceptStrategy groupInvitationAcceptStrategy
    ) {
        this.taskService = taskService;
        this.groupMessageSender = groupMessageSender;
        this.groupInvitationAcceptStrategy = groupInvitationAcceptStrategy;
    }

    public void acceptInvitation(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.groupMessageSender.sendGroupMessage(player, new CannotDoThatGroupMessage());
            return;
        }

        this.groupInvitationAcceptStrategy.acceptInvitation(player.getUniqueId(), targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    LOGGER.error(
                            "An error occurred while trying to accept a group invitation for player {}",
                            player.getUniqueId(),
                            throwable
                    );
                    return GroupInvitationAcceptResult.INTERNAL_ERROR;
                })
                .thenAccept(result -> this.taskService.newSyncTask(() -> {
                    if (!player.isConnected()) {
                        return;
                    }

                    switch (result) {
                        case INTERNAL_ERROR -> this.groupMessageSender.sendGroupMessage(
                                player,
                                new InternalErrorGroupMessage()
                        );
                        case TARGET_NOT_FOUND -> this.groupMessageSender.sendGroupMessage(
                                player,
                                new TargetNotFoundGroupMessage()
                        );
                        case NOT_INVITED -> this.groupMessageSender.sendGroupMessage(
                                player,
                                new NotInvitedInGroupMessage()
                        );
                        case SUCCESS -> this.groupMessageSender.sendGroupMessage(
                                player,
                                Component.text("You have accepted the group invitation!", NamedTextColor.GREEN)
                        );
                    }
                }).execute());
    }

}

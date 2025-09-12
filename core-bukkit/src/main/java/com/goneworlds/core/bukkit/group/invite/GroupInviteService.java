package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.*;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupInviteService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupInviteService.class);

    private final TaskService taskService;
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;
    private final GroupInviteStrategy groupInviteStrategy;

    @Inject
    public GroupInviteService(
            TaskService taskService,
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender,
            GroupInviteStrategy groupInviteStrategy
    ) {
        this.taskService = taskService;
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
        this.groupInviteStrategy = groupInviteStrategy;
    }

    public void playerSendInvitation(@NotNull Player sender, @NotNull String targetName) {
        Preconditions.checkNotNull(sender);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(sender.isConnected());

        UUID playerId = sender.getUniqueId();

        if (sender.getName().equalsIgnoreCase(targetName)) {
            this.groupMessageSender.sendGroupMessage(sender, new CannotInviteSelfGroupMessage());
            return;
        }

        Group group = this.groupRepository.getByPlayerId(playerId).orElse(null);
        if (group == null) {
            this.groupMessageSender.sendGroupMessage(sender, new NotInGroupMessage());
            return;
        }

        if (group.isMember(targetName)) {
            this.groupMessageSender.sendGroupMessage(sender, new TargetAlreadyInGroupMessage());
            return;
        }

        this.groupInviteStrategy.invite(playerId, targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    LOGGER.error(
                            "An error occurred while trying to send a group invitation from player {} to target name {}",
                            playerId,
                            targetName,
                            throwable
                    );
                    return GroupInviteResult.INTERNAL_ERROR;
                })
                .thenAccept(result -> this.taskService.newSyncTask(() -> {
                    if (!sender.isConnected()) {
                        return;
                    }
                    switch (result) {
                        case TARGET_NOT_FOUND -> this.groupMessageSender.sendGroupMessage(
                                sender,
                                new TargetNotFoundGroupMessage()
                        );
                        case TARGET_ALREADY_INVITED -> this.groupMessageSender.sendGroupMessage(
                                sender,
                                new TargetAlreadyInvitedGroupMessage(targetName)
                        );
                        case GROUP_IS_FULL -> this.groupMessageSender.sendGroupMessage(
                                sender,
                                new AlreadyFullGroupMessage()
                        );
                        case INTERNAL_ERROR -> this.groupMessageSender.sendGroupMessage(
                                sender,
                                new InternalErrorGroupMessage()
                        );
                        case SUCCESS -> this.groupMessageSender.sendGroupMessage(
                                sender,
                                new SuccessfullyInvitedGroupMessage()
                        );
                        default -> throw new IllegalStateException("Unexpected value: " + result);
                    }
                }).execute());
    }

    public void playerReceiveInvitation(@NotNull Player target, @NotNull String senderName) {
        Preconditions.checkNotNull(target);
        Preconditions.checkNotNull(senderName);
        Preconditions.checkArgument(target.isConnected());

        TextComponent accept = Component.text("[Accept]", NamedTextColor.GREEN)
                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND, "/group invitation accept " + senderName))
                .hoverEvent(HoverEvent.hoverEvent(HoverEvent.Action.SHOW_TEXT, Component.text("Accept", NamedTextColor.GREEN)
                        .append(Component.space())
                        .append(Component.text(senderName, NamedTextColor.GRAY))
                        .append(Component.space())
                        .append(Component.text("'s group invitation!", NamedTextColor.GREEN))
                ));

        TextComponent decline = Component.text("[Decline]", NamedTextColor.RED)
                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND, "/group invitation decline " + senderName))
                .hoverEvent(HoverEvent.hoverEvent(HoverEvent.Action.SHOW_TEXT, Component.text("Decline", NamedTextColor.RED)
                        .append(Component.space())
                        .append(Component.text(senderName, NamedTextColor.GRAY))
                        .append(Component.space())
                        .append(Component.text("'s group invitation", NamedTextColor.RED))
                ));

        this.groupMessageSender.sendGroupMessage(target, Component.text("Invitation", NamedTextColor.WHITE)
                .append(Component.space())
                .append(Component.text("request received", NamedTextColor.GREEN))
                .append(Component.space())
                .append(Component.text("from", NamedTextColor.WHITE))
                .append(Component.space())
                .append(Component.text(senderName, NamedTextColor.GREEN))
                .append(Component.space())
                .append(Component.text("Do you want to join?", NamedTextColor.WHITE))
                .append(Component.space())
                .append(accept)
                .append(Component.space())
                .append(decline)
        );
    }

    public void groupMemberInvitePlayer(@NotNull Player sender, @NotNull String inviterName, @NotNull String inviteeName) {
        Preconditions.checkNotNull(sender);
        Preconditions.checkNotNull(inviterName);
        Preconditions.checkNotNull(inviteeName);
        Preconditions.checkArgument(sender.isConnected());

        this.groupMessageSender.sendGroupMessage(sender, Component.text(inviterName, NamedTextColor.GREEN)
                .append(Component.space())
                .append(Component.text("has", NamedTextColor.WHITE))
                .append(Component.space())
                .append(Component.text("invited", NamedTextColor.GREEN))
                .append(Component.space())
                .append(Component.text(inviteeName, NamedTextColor.GREEN))
                .append(Component.space())
                .append(Component.text("to join the group", NamedTextColor.WHITE))
        );
    }
}

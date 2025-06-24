package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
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

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 1/14/25
 */

public class DefaultGroupInviteService implements GroupInviteService {
    private final TaskService taskService;
    private final GroupMessageSender groupMessageSender;
    private final GroupInviteStrategy groupInviteStrategy;

    @Inject
    public DefaultGroupInviteService(TaskService taskService,
                                     GroupMessageSender groupMessageSender,
                                     GroupInviteStrategy groupInviteStrategy) {
        this.taskService = taskService;
        this.groupMessageSender = groupMessageSender;
        this.groupInviteStrategy = groupInviteStrategy;
    }

    @Override
    public void playerSendInvitation(@NotNull Player sender, @NotNull String targetName) {
        Preconditions.checkNotNull(sender);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(sender.isConnected());

        if (sender.getName().equalsIgnoreCase(targetName)) {
            sender.sendMessage(Component.text("You cannot invite yourself to the group!", NamedTextColor.RED));
            return;
        }

        UUID playerId = sender.getUniqueId();

        this.groupInviteStrategy.invite(playerId, targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .thenAccept(result -> this.taskService.newSyncTask(() -> {
                    if (!sender.isConnected()) {
                        return;
                    }
                    switch (result) {
                        case TARGET_NOT_FOUND ->
                                sender.sendMessage(Component.text("Could not find player with name", NamedTextColor.RED)
                                        .append(Component.space())
                                        .append(Component.text(targetName, NamedTextColor.GRAY)));
                        case TARGET_ALREADY_INVITED ->
                                sender.sendMessage(Component.text("A group invitation has already been sent to", NamedTextColor.RED)
                                        .append(Component.space())
                                        .append(Component.text(targetName, NamedTextColor.GRAY)));
                        case TARGET_ALREADY_IN_GROUP ->
                                sender.sendMessage(Component.text("Player is already in a group", NamedTextColor.RED));
                        case GROUP_IS_FULL -> sender.sendMessage(Component.text("Group is full", NamedTextColor.RED));
                        case TARGET_IN_GAME ->
                                sender.sendMessage(Component.text("Player is in game", NamedTextColor.RED));
                    }
                }).execute())
                .exceptionally(throwable -> {
                    this.taskService.newSyncTask(() -> {
                        if (!sender.isConnected()) {
                            return;
                        }
                        sender.sendMessage(Component.text("An error occurred while sending the group invitation. ", NamedTextColor.RED)
                                .append(Component.text(throwable.getMessage(), NamedTextColor.RED)));
                    }).execute();
                    return null;
                });
    }

    @Override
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

    @Override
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

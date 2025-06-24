package com.goneworlds.core.bukkit.group.invitation;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.InvitationExpiredMessage;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 20/01/2025
 */

public class GroupInvitationExpiredRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupInvitationExpiredRabbitConsumer(TaskService taskService,
                                                PlayerAdapter playerAdapter,
                                                GroupMessageSender groupMessageSender) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.groupMessageSender = groupMessageSender;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        InvitationExpiredMessage invitationExpiredMessage;
        try {
            invitationExpiredMessage = InvitationExpiredMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            UUID playerId = UUID.fromString(invitationExpiredMessage.getPlayerId());
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.groupMessageSender.sendGroupMessage(player, Component.text("Invitation", NamedTextColor.WHITE)
                    .append(Component.space())
                    .append(Component.text("request", NamedTextColor.RED))
                    .append(Component.space())
                    .append(Component.text("sent to", NamedTextColor.WHITE))
                    .append(Component.space())
                    .append(Component.text(invitationExpiredMessage.getInviterName(), NamedTextColor.RED))
                    .append(Component.space())
                    .append(Component.text("has", NamedTextColor.WHITE))
                    .append(Component.space())
                    .append(Component.text("expired", NamedTextColor.RED)));
        }).execute();
    }
}

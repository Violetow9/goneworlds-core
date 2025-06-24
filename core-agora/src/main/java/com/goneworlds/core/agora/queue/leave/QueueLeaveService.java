package com.goneworlds.core.agora.queue.leave;

import com.goneworlds.core.agora.queue.QueueMessageSender;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 12/16/24
 */

public class QueueLeaveService {
    private static final Logger LOGGER = LoggerFactory.getLogger(QueueLeaveService.class);

    private final PluginManager pluginManager;
    private final TaskService taskService;
    private final HotbarService hotbarService;
    private final QueueMessageSender queueMessageSender;
    private final QueueLeaveStrategy queueLeaveStrategy;

    @Inject
    public QueueLeaveService(
            PluginManager pluginManager,
            TaskService taskService,
            HotbarService hotbarService,
            QueueMessageSender queueMessageSender,
            QueueLeaveStrategy queueLeaveStrategy
    ) {
        this.pluginManager = pluginManager;
        this.taskService = taskService;
        this.hotbarService = hotbarService;
        this.queueMessageSender = queueMessageSender;
        this.queueLeaveStrategy = queueLeaveStrategy;
    }

    public void playerLeaveQueue(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());
        UUID playerId = player.getUniqueId();

        this.hotbarService.removeHotbar(player);

        this.queueLeaveStrategy.queueLeave(playerId)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenComplete((unused, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.warn("An error occurred while leaving the queue for player: {}", playerId, throwable);
                        this.pluginManager.callEvent(
                                new QueueLeaveEvent(player, QueueLeaveResult.INTERNAL_ERROR)
                        );
                        return;
                    }
                    this.pluginManager.callEvent(
                            new QueueLeaveEvent(player, QueueLeaveResult.SUCCESS)
                    );
                }).execute());
    }

    public void queueEntryMemberLeaveQueue(@NotNull Player player, @NotNull String memberName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(memberName);
        Preconditions.checkArgument(player.isConnected());

        this.queueMessageSender.sendMessage(
                player,
                Component.text(memberName, NamedTextColor.RED)
                        .append(Component.space())
                        .append(Component.text("left", NamedTextColor.RED))
                        .append(Component.space())
                        .append(Component.text("the queue!", NamedTextColor.WHITE))
        );

        this.pluginManager.callEvent(
                new QueueLeaveEvent(player, QueueLeaveResult.SUCCESS)
        );
    }
}

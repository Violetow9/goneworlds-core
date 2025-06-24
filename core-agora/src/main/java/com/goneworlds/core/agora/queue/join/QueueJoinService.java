package com.goneworlds.core.agora.queue.join;

import com.goneworlds.core.agora.queue.QueueMessageSender;
import com.goneworlds.core.agora.queue.QueueRepository;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 12/16/24
 */

public class QueueJoinService {
    private static final Logger LOGGER = LoggerFactory.getLogger(QueueJoinService.class);

    private final Plugin plugin;
    private final TaskService taskService;
    private final HotbarService hotbarService;
    private final QueueRepository queueRepository;
    private final QueueMessageSender queueMessageSender;
    private final QueueJoinStrategy queueJoinStrategy;

    @Inject
    public QueueJoinService(
            Plugin plugin,
            TaskService taskService,
            HotbarService hotbarService,
            QueueRepository queueRepository,
            QueueMessageSender queueMessageSender,
            QueueJoinStrategy queueJoinStrategy
    ) {
        this.plugin = plugin;
        this.taskService = taskService;
        this.hotbarService = hotbarService;
        this.queueRepository = queueRepository;
        this.queueMessageSender = queueMessageSender;
        this.queueJoinStrategy = queueJoinStrategy;
    }

    public void playerJoinQueue(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());
        UUID playerId = player.getUniqueId();

        if (this.queueRepository.isInQueue(playerId)) {
            LOGGER.warn("Player {} is already in queue", playerId);
            return;
        }

        this.hotbarService.removeHotbar(player);
        
        this.queueJoinStrategy.queueJoin(playerId)
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    LOGGER.warn("An error occurred while joining the queue for player: {}", playerId, throwable);
                    return QueueJoinResult.INTERNAL_ERROR;
                })
                .thenAccept(result -> this.taskService.newSyncTask(() -> {
                    if (!player.isConnected()) {
                        return;
                    }
                    this.plugin.getServer().getPluginManager().callEvent(
                            new QueueJoinEvent(player, result)
                    );
                }).execute());
    }

    public void groupLeaderJoinQueue(@NotNull Player player, @NotNull String leaderName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(leaderName);
        Preconditions.checkArgument(player.isConnected());

        this.queueMessageSender.sendMessage(
                player,
                Component.text(leaderName, NamedTextColor.GREEN)
                        .append(Component.space())
                        .append(Component.text("joined", NamedTextColor.GREEN))
                        .append(Component.space())
                        .append(Component.text("the queue!", NamedTextColor.WHITE))
        );

        this.plugin.getServer().getPluginManager().callEvent(
                new QueueJoinEvent(player, QueueJoinResult.SUCCESS)
        );
    }
}

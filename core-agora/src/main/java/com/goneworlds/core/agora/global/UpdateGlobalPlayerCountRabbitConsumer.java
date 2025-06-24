package com.goneworlds.core.agora.global;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scoreboard.Scoreboard;
import com.goneworlds.core.bukkit.scoreboard.ScoreboardService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.UpdateGlobalPlayerCountMessage;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class UpdateGlobalPlayerCountRabbitConsumer implements RabbitMessageConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(UpdateGlobalPlayerCountRabbitConsumer.class);

    private final Plugin plugin;
    private final TaskService taskService;
    private final ScoreboardService scoreboardService;
    private final GlobalPlayerCountService globalPlayerCountService;

    @Inject
    public UpdateGlobalPlayerCountRabbitConsumer(Plugin plugin,
                                                 TaskService taskService,
                                                 ScoreboardService scoreboardService,
                                                 GlobalPlayerCountService globalPlayerCountService) {
        this.plugin = plugin;
        this.taskService = taskService;
        this.scoreboardService = scoreboardService;
        this.globalPlayerCountService = globalPlayerCountService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        UpdateGlobalPlayerCountMessage updateGlobalPlayerCountMessage;
        try {
            updateGlobalPlayerCountMessage = UpdateGlobalPlayerCountMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        int globalPlayerCount = updateGlobalPlayerCountMessage.getCount();
        this.globalPlayerCountService.setPlayerCount(globalPlayerCount);

        this.taskService.newSyncTask(() -> {
            for (Player player : this.plugin.getServer().getOnlinePlayers()) {
                Scoreboard scoreboard = this.scoreboardService.findScoreboardByPlayerId(player.getUniqueId()).orElse(null);
                if (scoreboard == null) {
                    LOGGER.warn("Scoreboard not found for player {}", player.getName());
                    continue;
                }
                scoreboard.line(6, Component.text("Players:", NamedTextColor.GREEN)
                        .append(Component.space())
                        .append(Component.text(globalPlayerCount, NamedTextColor.WHITE)));
            }
        }).execute();
    }
}

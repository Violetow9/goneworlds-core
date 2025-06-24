package com.goneworlds.core.agora.hero.selection.leave;

import com.goneworlds.core.agora.hero.selection.HeroSelectionRepository;
import com.goneworlds.core.agora.queue.QueueMessageSender;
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

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class DefaultHeroSelectionLeaveService implements HeroSelectionLeaveService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultHeroSelectionLeaveService.class);

    private final Plugin plugin;
    private final TaskService taskService;
    private final QueueMessageSender queueMessageSender;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionLeaveStrategy heroSelectionLeaveStrategy;

    @Inject
    public DefaultHeroSelectionLeaveService(Plugin plugin,
                                            TaskService taskService,
                                            QueueMessageSender queueMessageSender,
                                            HeroSelectionRepository heroSelectionRepository,
                                            HeroSelectionLeaveStrategy heroSelectionLeaveStrategy) {
        this.plugin = plugin;
        this.taskService = taskService;
        this.queueMessageSender = queueMessageSender;
        this.heroSelectionRepository = heroSelectionRepository;
        this.heroSelectionLeaveStrategy = heroSelectionLeaveStrategy;
    }

    @Override
    public void leaveHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        this.heroSelectionLeaveStrategy.leave(player.getUniqueId())
                .orTimeout(10, TimeUnit.SECONDS)
                .whenComplete(((unused, throwable) -> this.taskService.newSyncTask(() -> {
                    this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());

                    if (throwable != null) {
                        LOGGER.warn("An error occurred while leaving the hero selection for player: {}", player.getUniqueId(), throwable);
                        this.plugin.getServer().getPluginManager().callEvent(new HeroSelectionLeaveEvent(player, HeroSelectionLeaveResult.INTERNAL_ERROR));
                        return;
                    }

                    this.plugin.getServer().getPluginManager().callEvent(new HeroSelectionLeaveEvent(player, HeroSelectionLeaveResult.SUCCESS));
                }).execute()));
    }

    @Override
    public void groupMemberLeaveHeroSelection(@NotNull Player player, @NotNull String memberName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(memberName);
        Preconditions.checkArgument(player.isConnected());

        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
        this.queueMessageSender.sendMessage(player, Component.text(memberName, NamedTextColor.GRAY)
                .append(Component.space())
                .append(Component.text("has left the hero selection.", NamedTextColor.RED)));
        this.plugin.getServer().getPluginManager().callEvent(new HeroSelectionLeaveEvent(player, HeroSelectionLeaveResult.SUCCESS));
    }
}

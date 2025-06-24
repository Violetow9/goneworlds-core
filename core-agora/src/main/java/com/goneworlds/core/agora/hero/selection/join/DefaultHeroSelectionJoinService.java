package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class DefaultHeroSelectionJoinService implements HeroSelectionJoinService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultHeroSelectionJoinService.class);

    private final Plugin plugin;
    private final TaskService taskService;
    private final HotbarService hotbarService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionJoinStrategy heroSelectionJoinStrategy;

    @Inject
    public DefaultHeroSelectionJoinService(Plugin plugin,
                                           TaskService taskService,
                                           HotbarService hotbarService,
                                           HeroSelectionRepository heroSelectionRepository,
                                           HeroSelectionJoinStrategy heroSelectionJoinStrategy) {
        this.plugin = plugin;
        this.taskService = taskService;
        this.hotbarService = hotbarService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.heroSelectionJoinStrategy = heroSelectionJoinStrategy;
    }

    @Override
    public void playerJoinHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();
        this.hotbarService.removeHotbar(player);

        this.heroSelectionJoinStrategy.join(playerId)
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    LOGGER.warn("An error occurred while joining the hero selection for player: {}", playerId, throwable);
                    return HeroSelectionJoinResult.INTERNAL_ERROR;
                })
                .thenAccept(result -> this.taskService.newSyncTask(() -> {
                    if (!player.isConnected()) {
                        return;
                    }

                    this.plugin.getServer().getPluginManager().callEvent(new HeroSelectionJoinEvent(player, result));
                }).execute());
    }

    @Override
    public void leaderJoinHeroSelection(@NotNull Player player, @NotNull HeroSelection heroSelection) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(heroSelection);
        Preconditions.checkArgument(player.isConnected());

        this.hotbarService.removeHotbar(player);
        this.heroSelectionRepository.save(heroSelection);
        this.plugin.getServer().getPluginManager().callEvent(new OpenHeroSelectionMenuEvent(player, heroSelection));
    }
}

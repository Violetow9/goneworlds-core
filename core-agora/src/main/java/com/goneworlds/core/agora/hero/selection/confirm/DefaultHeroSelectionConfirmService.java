package com.goneworlds.core.agora.hero.selection.confirm;

import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.agora.hero.selection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuService;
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

public class DefaultHeroSelectionConfirmService implements HeroSelectionConfirmService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultHeroSelectionConfirmService.class);

    private final Plugin plugin;
    private final TaskService taskService;
    private final MenuService menuService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionConfirmStrategy heroSelectionConfirmStrategy;

    @Inject
    public DefaultHeroSelectionConfirmService(Plugin plugin,
                                              TaskService taskService,
                                              MenuService menuService,
                                              HeroSelectionRepository heroSelectionRepository,
                                              HeroSelectionConfirmStrategy heroSelectionConfirmStrategy) {
        this.plugin = plugin;
        this.taskService = taskService;
        this.menuService = menuService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.heroSelectionConfirmStrategy = heroSelectionConfirmStrategy;
    }

    @Override
    public void playerConfirmHeroSelection(@NotNull HeroSelection heroSelection) {
        this.heroSelectionConfirmStrategy.confirmHeroSelection(heroSelection.playerId())
                .orTimeout(10, TimeUnit.SECONDS)
                .whenComplete((unused, throwable) -> {
                    if (throwable != null) {
                        LOGGER.warn("An error occurred while confirming the hero selection for player: {}", heroSelection.playerId(), throwable);
                        return;
                    }
                    this.taskService.newSyncTask(() -> {
                        Menu menu = this.menuService.getMenuEntry(heroSelection.playerId()).orElseThrow().menu();
                        HeroSelectionQueueEntryMember queueEntryMember = heroSelection.getMember();

                        this.plugin.getServer().getPluginManager().callEvent(new HeroSelectionConfirmEvent(
                                queueEntryMember,
                                menu
                        ));
                    }).execute();
                });
    }

    @Override
    public void groupMemberConfirmHeroSelection(@NotNull Player player, @NotNull UUID memberId) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        Menu menu = this.menuService.getMenuEntry(player.getUniqueId()).orElseThrow().menu();
        HeroSelection heroSelection = this.heroSelectionRepository.getByPlayerId(player.getUniqueId()).orElseThrow();
        HeroSelectionQueueEntryMember queueEntryMember = heroSelection.queueEntry().member(memberId).orElseThrow();

        this.plugin.getServer().getPluginManager().callEvent(new HeroSelectionConfirmEvent(
                queueEntryMember,
                menu
        ));
    }
}

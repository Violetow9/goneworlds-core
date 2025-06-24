package com.goneworlds.core.agora.hero.selection.select.secondary;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.agora.hero.selection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.menu.MenuEntry;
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

public class DefaultSelectSecondaryHeroService implements SelectSecondaryHeroService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultSelectSecondaryHeroService.class);

    private final Plugin plugin;
    private final TaskService taskService;
    private final MenuService menuService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final SelectSecondaryHeroStrategy selectSecondaryHeroStrategy;

    @Inject
    public DefaultSelectSecondaryHeroService(Plugin plugin,
                                             TaskService taskService,
                                             MenuService menuService,
                                             HeroSelectionRepository heroSelectionRepository,
                                             SelectSecondaryHeroStrategy selectSecondaryHeroStrategy) {
        this.plugin = plugin;
        this.taskService = taskService;
        this.menuService = menuService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.selectSecondaryHeroStrategy = selectSecondaryHeroStrategy;
    }

    @Override
    public void playerSelectSecondaryHero(@NotNull HeroSelection heroSelection, @NotNull Hero hero) {
        this.selectSecondaryHeroStrategy.selectSecondaryHero(heroSelection.playerId(), hero.id())
                .orTimeout(10, TimeUnit.SECONDS)
                .whenComplete((unused, throwable) -> {
                    if (throwable != null) {
                        LOGGER.warn("An error occurred while selecting the secondary hero for player: {}", heroSelection.playerId(), throwable);
                        return;
                    }
                    this.taskService.newSyncTask(() -> {
                        MenuEntry menuEntry = this.menuService.getMenuEntry(heroSelection.playerId()).orElseThrow();
                        HeroSelectionQueueEntryMember queueEntryMember = heroSelection.getMember();

                        queueEntryMember.setSecondaryHeroId(hero.id());

                        this.plugin.getServer().getPluginManager().callEvent(new SelectSecondaryHeroEvent(
                                queueEntryMember,
                                menuEntry.menu(),
                                heroSelection,
                                hero
                        ));
                    }).execute();
                });
    }

    @Override
    public void groupMemberSelectSecondaryHero(@NotNull Player player, @NotNull UUID memberId, @NotNull Hero hero) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        MenuEntry menuEntry = this.menuService.getMenuEntry(player.getUniqueId()).orElseThrow();
        HeroSelection heroSelection = this.heroSelectionRepository.getByPlayerId(player.getUniqueId()).orElseThrow();
        HeroSelectionQueueEntryMember member = heroSelection.queueEntry().member(memberId).orElseThrow();

        member.setSecondaryHeroId(hero.id());

        this.plugin.getServer().getPluginManager().callEvent(new SelectSecondaryHeroEvent(
                member,
                menuEntry.menu(),
                heroSelection,
                hero
        ));
    }
}

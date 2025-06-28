package com.goneworlds.core.agora.hero.selection.select;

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

public class SelectHeroService {
    private static final Logger LOGGER = LoggerFactory.getLogger(SelectHeroService.class);

    private final Plugin plugin;
    private final TaskService taskService;
    private final MenuService menuService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final SelectHeroStrategy selectHeroStrategy;

    @Inject
    public SelectHeroService(
            Plugin plugin,
            TaskService taskService,
            MenuService menuService,
            HeroSelectionRepository heroSelectionRepository,
            SelectHeroStrategy selectHeroStrategy
    ) {
        this.plugin = plugin;
        this.taskService = taskService;
        this.menuService = menuService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.selectHeroStrategy = selectHeroStrategy;
    }

    public void playerSelectHero(
            @NotNull HeroSelection heroSelection,
            @NotNull Hero hero
    ) {
        HeroSelectionQueueEntryMember member = heroSelection.getMember();

        if (member.isHeroSelected(hero)) {
            return;
        }

        SelectHeroPriority priority = SelectHeroPriorityUtils
                .getNextPriority(member.heroSelectionPriorities())
                .orElse(null);
        if (priority == null) {
            return;
        }

        this.selectHeroStrategy.selectHero(heroSelection.playerId(), hero.id(), priority)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenComplete((unused, throwable) -> {
                    if (throwable != null) {
                        LOGGER.warn("An error occurred while selecting the primary hero for player: {}",
                                heroSelection.playerId(), throwable
                        );
                        return;
                    }

                    this.taskService.newSyncTask(() -> {
                        MenuEntry menuEntry = this.menuService
                                .getMenuEntry(heroSelection.playerId())
                                .orElseThrow();
                        member.selectHero(priority, hero);

                        this.plugin.getServer().getPluginManager().callEvent(new SelectHeroEvent(
                                member,
                                menuEntry.menu(),
                                heroSelection,
                                hero,
                                priority
                        ));
                    }).execute();
                });
    }

    public void groupMemberSelectHero(
            @NotNull Player player,
            @NotNull UUID memberId,
            @NotNull Hero hero,
            @NotNull SelectHeroPriority priority
    ) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        MenuEntry menuEntry = this.menuService.getMenuEntry(player.getUniqueId()).orElseThrow();
        HeroSelection heroSelection = this.heroSelectionRepository.getByPlayerId(player.getUniqueId()).orElseThrow();
        HeroSelectionQueueEntryMember member = heroSelection.queueEntry().member(memberId).orElseThrow();

        member.selectHero(priority, hero);

        this.plugin.getServer().getPluginManager().callEvent(new SelectHeroEvent(
                member,
                menuEntry.menu(),
                heroSelection,
                hero,
                priority
        ));
    }
}

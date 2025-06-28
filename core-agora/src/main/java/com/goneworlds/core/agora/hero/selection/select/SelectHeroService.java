package com.goneworlds.core.agora.hero.selection.select;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.selection.*;
import com.goneworlds.core.agora.queue.join.QueueJoinService;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuEntry;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectHeroService {
    private final MenuService menuService;
    private final QueueJoinService queueJoinService;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public SelectHeroService(
            MenuService menuService,
            QueueJoinService queueJoinService,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.menuService = menuService;
        this.queueJoinService = queueJoinService;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public void playerSelectHero(
            @NotNull Menu menu,
            @NotNull HeroSelectionQueueEntry queueEntry,
            @NotNull HeroSelectionQueueEntryMember member,
            @NotNull Hero hero,
            @NotNull SelectHeroPriority priority
    ) {
        member.selectHero(priority, hero);
        menu.set(priority.getRow(), member.column(), MenuButton.of(hero::icon));

        if (queueEntry.isEveryoneReady()) {
            menu.set(5, 5, new HeroSelectionJoinQueueButtonAdapter(
                    this.menuService,
                    this.queueJoinService,
                    this.heroSelectionRepository,
                    queueEntry
            ));
        }
    }

    public void groupMemberSelectHero(
            @NotNull Player player,
            @NotNull UUID memberId,
            @NotNull Hero hero,
            @NotNull SelectHeroPriority priority
    ) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();
        MenuEntry menuEntry = this.menuService.getMenuEntry(playerId)
                .orElseThrow();
        HeroSelection heroSelection = this.heroSelectionRepository.getByPlayerId(playerId)
                .orElseThrow();
        HeroSelectionQueueEntryMember member = heroSelection.queueEntry().member(memberId)
                .orElseThrow();

        playerSelectHero(menuEntry.menu(), heroSelection.queueEntry(), member, hero, priority);
    }
}

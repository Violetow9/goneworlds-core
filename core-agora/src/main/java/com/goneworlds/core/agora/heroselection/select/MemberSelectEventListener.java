package com.goneworlds.core.agora.heroselection.select;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.inject.Inject;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

/**
 * Created by Violetow9 on 9/26/25
 */

public class MemberSelectEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(MemberSelectEventListener.class);

    private final MenuService menuService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final SelectMenu selectMenu;

    @Inject
    public MemberSelectEventListener(
            MenuService menuService,
            HeroSelectionRepository heroSelectionRepository,
            SelectMenu selectMenu
    ) {
        this.menuService = menuService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.selectMenu = selectMenu;
    }

    @EventHandler
    public void onMemberSelect(MemberSelectEvent event) {
        Player player = event.getPlayer();
        UUID memberId = event.getMemberId();
        Hero hero = event.getHero();
        SelectPriority priority = event.getSelectPriority();

        UUID playerId = player.getUniqueId();

        HeroSelection heroSelection = this.heroSelectionRepository
                .getByPlayerId(playerId)
                .orElse(null);

        if (heroSelection == null) {
            LOGGER.warn("Player {} is not in a hero selection", playerId);
            return;
        }

        HeroSelectionQueueEntry.Member member = heroSelection.queueEntry()
                .member(memberId)
                .orElse(null);

        if (member == null) {
            LOGGER.warn(
                    "No member {} found in hero selection {}",
                    playerId,
                    heroSelection
            );
            return;
        }

        Menu menu = this.menuService.getMenu(player).orElse(null);
        if (menu == null) {
            LOGGER.warn("No menu found for player {}", playerId);
            return;
        }

        member.selectHero(hero);
        this.selectMenu.selectHero(menu, hero, member, priority);

        player.playSound(
                player,
                Sound.ENTITY_PLAYER_LEVELUP,
                1.0f,
                1.0f
        );
    }
}

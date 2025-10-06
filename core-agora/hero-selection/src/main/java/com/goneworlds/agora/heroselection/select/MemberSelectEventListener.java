package com.goneworlds.agora.heroselection.select;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.agora.hero.HeroRepository;
import com.goneworlds.agora.heroselection.HeroSelection;
import com.goneworlds.agora.heroselection.HeroSelectionQueueEntryMember;
import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.api.menu.MenuButton;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.google.inject.Inject;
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
    private final HeroRepository heroRepository;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public MemberSelectEventListener(
            MenuService menuService,
            HeroRepository heroRepository,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.menuService = menuService;
        this.heroRepository = heroRepository;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    @EventHandler
    public void onMemberSelect(MemberSelectEvent event) {
        Player player = event.getPlayer();
        UUID memberId = event.getMemberId();
        String heroId = event.getHeroId();
        SelectPriority priority = event.getSelectPriority();

        Hero hero = this.heroRepository.getById(heroId).orElse(null);
        if (hero == null) {
            LOGGER.warn(
                    "Player {} selected unknown hero ID {} for member ID {} with priority {}",
                    player.getName(),
                    heroId,
                    memberId,
                    priority
            );
            return;
        }

        UUID playerId = player.getUniqueId();
        HeroSelection heroSelection = this.heroSelectionRepository.getByPlayerId(playerId)
                .orElseThrow();
        HeroSelectionQueueEntryMember member = heroSelection.queueEntry().member(memberId)
                .orElseThrow();

        member.selectHero(priority, hero);
        heroSelection.menu().set(
                priority.getRow(),
                member.column(),
                MenuButton.of(hero::icon)
        );
    }
}

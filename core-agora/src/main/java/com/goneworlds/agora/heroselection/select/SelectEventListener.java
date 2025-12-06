package com.goneworlds.agora.heroselection.select;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.agora.heroselection.HeroSelectionMember;
import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 9/26/25
 */

@Singleton
public class SelectEventListener implements Listener {
    private final MenuService menuService;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public SelectEventListener(
            MenuService menuService,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.menuService = menuService;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    @EventHandler
    public void onSelect(SelectEvent event) {
        Player player = event.getPlayer();
        HeroSelectionMember member = event.getMember();
        Hero hero = event.getHero();
        SelectPriority priority = event.getSelectPriority();

        Menu menu = this.menuService.getMenu(player).orElseThrow();

        member.selectHero(hero);

        menu.set(
                priority.getRow(),
                member.column(),
                MenuButton.of(hero::icon)
        );

        player.playSound(
                player,
                Sound.ENTITY_PLAYER_LEVELUP,
                1.0f,
                1.0f
        );
    }
}

package com.goneworlds.agora.heroselection.join;

import com.goneworlds.agora.heroselection.HeroSelection;
import com.goneworlds.agora.heroselection.HeroSelectionBinding;
import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.menu.MenuAdapter;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 9/25/25
 */

@Singleton
public class JoinEventListener implements Listener {
    private final MenuService menuService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final MenuAdapter menuAdapter;

    @Inject
    public JoinEventListener(
            MenuService menuService,
            HeroSelectionRepository heroSelectionRepository,
            @HeroSelectionBinding MenuAdapter menuAdapter
    ) {
        this.menuService = menuService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.menuAdapter = menuAdapter;
    }

    @EventHandler
    public void onHeroSelectionJoinEvent(JoinEvent event) {
        Player player = event.getPlayer();
        HeroSelection heroSelection = event.getHeroSelection();

        this.heroSelectionRepository.save(
                player.getUniqueId(),
                heroSelection
        );

        this.menuService.openMenu(player, this.menuAdapter);
    }
}

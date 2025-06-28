package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.agora.hero.HeroRepository;
import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionMenuAdapter;
import com.goneworlds.core.agora.hero.selection.leave.HeroSelectionLeaveService;
import com.goneworlds.core.agora.hero.selection.select.SelectHeroService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class OpenHeroSelectionMenuEventListener implements Listener {
    private final MenuService menuService;
    private final HeroRepository heroRepository;
    private final HeroSelectionLeaveService heroSelectionLeaveService;
    private final SelectHeroService selectHeroService;

    @Inject
    public OpenHeroSelectionMenuEventListener(
            MenuService menuService,
            HeroRepository heroRepository,
            HeroSelectionLeaveService heroSelectionLeaveService,
            SelectHeroService selectHeroService
    ) {
        this.menuService = menuService;
        this.heroRepository = heroRepository;
        this.heroSelectionLeaveService = heroSelectionLeaveService;
        this.selectHeroService = selectHeroService;
    }

    @EventHandler
    public void onHeroSelectionJoin(OpenHeroSelectionMenuEvent event) {
        Player player = event.getPlayer();
        HeroSelection heroSelection = event.getHeroSelection();

        this.menuService.openMenu(player, new HeroSelectionMenuAdapter(
                this.heroRepository,
                this.heroSelectionLeaveService,
                this.selectHeroService,
                heroSelection
        ));
    }
}

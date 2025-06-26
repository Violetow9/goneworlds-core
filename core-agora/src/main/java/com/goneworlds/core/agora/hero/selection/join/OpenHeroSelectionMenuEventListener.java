package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.agora.hero.HeroService;
import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionMenuAdapter;
import com.goneworlds.core.agora.hero.selection.leave.HeroSelectionLeaveService;
import com.goneworlds.core.agora.hero.selection.select.primary.SelectPrimaryHeroService;
import com.goneworlds.core.agora.hero.selection.select.secondary.SelectSecondaryHeroService;
import com.goneworlds.core.agora.hero.selection.select.tertiary.SelectTertiaryHeroService;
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
    private final HeroService heroService;
    private final HeroSelectionLeaveService heroSelectionLeaveService;
    private final SelectPrimaryHeroService selectPrimaryHeroService;
    private final SelectSecondaryHeroService selectSecondaryHeroService;
    private final SelectTertiaryHeroService selectTertiaryHeroService;

    @Inject
    public OpenHeroSelectionMenuEventListener(
            MenuService menuService,
            HeroService heroService,
            HeroSelectionLeaveService heroSelectionLeaveService,
            SelectPrimaryHeroService selectPrimaryHeroService,
            SelectSecondaryHeroService selectSecondaryHeroService,
            SelectTertiaryHeroService selectTertiaryHeroService
    ) {
        this.menuService = menuService;
        this.heroService = heroService;
        this.heroSelectionLeaveService = heroSelectionLeaveService;
        this.selectPrimaryHeroService = selectPrimaryHeroService;
        this.selectSecondaryHeroService = selectSecondaryHeroService;
        this.selectTertiaryHeroService = selectTertiaryHeroService;
    }

    @EventHandler
    public void onHeroSelectionJoin(OpenHeroSelectionMenuEvent event) {
        Player player = event.getPlayer();
        HeroSelection heroSelection = event.getHeroSelection();

        this.menuService.openMenu(player, new HeroSelectionMenuAdapter(
                this.heroService,
                this.heroSelectionLeaveService,
                this.selectPrimaryHeroService,
                this.selectSecondaryHeroService,
                this.selectTertiaryHeroService,
                heroSelection
        ));
    }
}

package com.goneworlds.agora.heroselection.join;

import com.goneworlds.agora.heroselection.HeroSelection;
import com.goneworlds.agora.heroselection.HeroSelectionBinding;
import com.goneworlds.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.api.menu.Menu;
import com.goneworlds.core.bukkit.api.menu.MenuAdapter;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/6/25
 */

public class JoinMenuOpener {
    private final MenuService menuService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final MenuAdapter menuAdapter;

    @Inject
    public JoinMenuOpener(
            MenuService menuService,
            HeroSelectionRepository heroSelectionRepository,
            @HeroSelectionBinding MenuAdapter menuAdapter
    ) {
        this.menuService = menuService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.menuAdapter = menuAdapter;
    }

    public void openMenu(@NotNull Player player, @NotNull HeroSelectionQueueEntry queueEntry) {
        Menu menu = this.menuService.openMenu(player, this.menuAdapter);

        HeroSelection heroSelection = new HeroSelection(player.getUniqueId(), menu, queueEntry);
        this.heroSelectionRepository.save(heroSelection);
    }
}

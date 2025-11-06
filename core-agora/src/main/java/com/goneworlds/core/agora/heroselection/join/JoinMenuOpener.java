package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelectionBinding;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuAdapter;
import com.goneworlds.core.bukkit.menu.MenuService;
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
    }
}

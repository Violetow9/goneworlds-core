package com.goneworlds.core.agora.heroselection.ready;

import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.agora.queue.join.JoinService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/10/25
 */

public class ReadyService {
    private final MenuService menuService;
    private final JoinService joinService;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public ReadyService(
            MenuService menuService,
            JoinService joinService,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.menuService = menuService;
        this.joinService = joinService;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public void joinQueue(@NotNull Player player) {
        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
        this.menuService.closeMenu(player);
        this.joinService.playerJoinQueue(player);
    }
}

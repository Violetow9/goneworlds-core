package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.agora.heroselection.HeroSelectionFiller;
import com.goneworlds.core.agora.heroselection.HeroSelectionMenuAdapter;
import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.agora.heroselection.leave.HeroSelectionLeaveService;
import com.goneworlds.core.agora.queue.join.QueueJoinService;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.menu.MenuService;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/5/25
 */

@RequiredArgsConstructor
public class SuccessHeroSelectionJoinHandler implements HeroSelectionJoinHandler {
    private final HotbarService hotbarService;
    private final MenuService menuService;
    private final QueueJoinService queueJoinService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionLeaveService heroSelectionLeaveService;
    private final HeroSelectionFiller heroSelectionFiller;
    private final HeroSelection heroSelection;

    @Override
    public void joinHeroSelection(@NotNull Player player) {
        this.hotbarService.removeHotbar(player);
        this.heroSelectionRepository.save(this.heroSelection);
        this.menuService.openMenu(player, new HeroSelectionMenuAdapter(
                this.menuService,
                this.queueJoinService,
                this.heroSelectionRepository,
                this.heroSelectionLeaveService,
                this.heroSelectionFiller,
                heroSelection
        ));
    }
}

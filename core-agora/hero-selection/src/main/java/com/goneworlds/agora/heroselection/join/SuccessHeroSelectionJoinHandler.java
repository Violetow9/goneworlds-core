package com.goneworlds.agora.heroselection.join;

import com.goneworlds.agora.heroselection.HeroSelection;
import com.goneworlds.agora.heroselection.HeroSelectionFiller;
import com.goneworlds.agora.heroselection.HeroSelectionMenuAdapter;
import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.agora.heroselection.leave.LeaveService;
import com.goneworlds.core.agora.queue.join.QueueJoinService;
import com.goneworlds.core.bukkit.menu.MenuService;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/5/25
 */

@RequiredArgsConstructor
public class SuccessHeroSelectionJoinHandler implements HeroSelectionJoinHandler {
    private final MenuService menuService;
    private final QueueJoinService queueJoinService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final LeaveService leaveService;
    private final HeroSelectionFiller heroSelectionFiller;
    private final HeroSelection heroSelection;

    @Override
    public void joinHeroSelection(@NotNull Player player) {
        this.menuService.openMenu(player, new HeroSelectionMenuAdapter(
                this.menuService,
                this.queueJoinService,
                this.heroSelectionRepository,
                this.leaveService,
                this.heroSelectionFiller,
                heroSelection
        ));
    }
}

package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.agora.heroselection.HeroSelectionFiller;
import com.goneworlds.core.agora.heroselection.HeroSelectionMenuAdapter;
import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.agora.heroselection.leave.HeroSelectionLeaveService;
import com.goneworlds.core.agora.queue.join.QueueJoinService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.bukkit.player.PlayerPendingService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 7/1/25
 */

public class HeroSelectionJoinEventListener implements Listener {
    private final PlayerPendingService playerPendingService;
    private final MenuService menuService;
    private final QueueJoinService queueJoinService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionLeaveService heroSelectionLeaveService;
    private final HeroSelectionFiller heroSelectionFiller;

    @Inject
    public HeroSelectionJoinEventListener(
            PlayerPendingService playerPendingService,
            MenuService menuService,
            QueueJoinService queueJoinService,
            HeroSelectionRepository heroSelectionRepository,
            HeroSelectionLeaveService heroSelectionLeaveService,
            HeroSelectionFiller heroSelectionFiller
    ) {
        this.playerPendingService = playerPendingService;
        this.menuService = menuService;
        this.queueJoinService = queueJoinService;
        this.heroSelectionFiller = heroSelectionFiller;
        this.heroSelectionRepository = heroSelectionRepository;
        this.heroSelectionLeaveService = heroSelectionLeaveService;
    }

    @EventHandler
    public void onJoin(HeroSelectionJoinEvent event) {
        Player player = event.getPlayer();
        HeroSelection heroSelection = event.getHeroSelection();

        this.playerPendingService.removePending(player.getUniqueId());
        this.heroSelectionRepository.save(heroSelection);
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

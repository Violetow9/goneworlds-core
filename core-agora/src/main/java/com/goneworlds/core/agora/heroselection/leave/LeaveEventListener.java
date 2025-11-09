package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.agora.heroselection.HeroSelectionMessageSender;
import com.goneworlds.core.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.agora.player.LobbyPlayerBinding;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 09/11/2025
 */

public class LeaveEventListener implements Listener {
    private final MenuService menuService;
    private final HotbarService hotbarService;
    private final Hotbar hotbar;
    private final HeroSelectionMessageSender heroSelectionMessageSender;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public LeaveEventListener(
            MenuService menuService,
            HotbarService hotbarService,
            @LobbyPlayerBinding Hotbar hotbar,
            HeroSelectionMessageSender heroSelectionMessageSender,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.menuService = menuService;
        this.hotbarService = hotbarService;
        this.hotbar = hotbar;
        this.heroSelectionMessageSender = heroSelectionMessageSender;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    @EventHandler
    public void onLeave(LeaveEvent event) {
        Player targetPlayer = event.getTargetPlayer();
        PlayerProfile targetProfile = event.getTargetProfile();
        PlayerProfile leaverProfile = event.getLeaverProfile();

        this.heroSelectionRepository.deleteByPlayerId(targetPlayer.getUniqueId());
        this.menuService.closeMenu(targetPlayer);
        this.hotbarService.giveHotbar(targetPlayer, this.hotbar);

        this.heroSelectionMessageSender.sendMessage(
                targetPlayer,
                new LeaveSuccessMessage(targetProfile, leaverProfile)
        );
    }
}

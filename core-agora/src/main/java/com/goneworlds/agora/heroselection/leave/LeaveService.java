package com.goneworlds.agora.heroselection.leave;

import com.goneworlds.agora.heroselection.HeroSelectionMessageSender;
import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.agora.player.LobbyPlayerBinding;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.lock.InteractionLocker;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerProfileRepository;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class LeaveService {
    private static final Logger LOGGER = LoggerFactory.getLogger(LeaveService.class);

    private final TaskService taskService;
    private final InteractionLocker interactionLocker;
    private final PlayerProfileRepository playerProfileRepository;
    private final MenuService menuService;
    private final HotbarService hotbarService;
    private final Hotbar hotbar;
    private final HeroSelectionMessageSender heroSelectionMessageSender;
    private final HeroSelectionRepository heroSelectionRepository;
    private final LeaveStrategy leaveStrategy;

    @Inject
    public LeaveService(
            TaskService taskService,
            InteractionLocker interactionLocker,
            PlayerProfileRepository playerProfileRepository,
            MenuService menuService,
            HotbarService hotbarService,
            @LobbyPlayerBinding Hotbar hotbar,
            HeroSelectionMessageSender heroSelectionMessageSender,
            HeroSelectionRepository heroSelectionRepository,
            LeaveStrategy leaveStrategy
    ) {
        this.taskService = taskService;
        this.interactionLocker = interactionLocker;
        this.playerProfileRepository = playerProfileRepository;
        this.menuService = menuService;
        this.hotbarService = hotbarService;
        this.hotbar = hotbar;
        this.heroSelectionMessageSender = heroSelectionMessageSender;
        this.heroSelectionRepository = heroSelectionRepository;
        this.leaveStrategy = leaveStrategy;
    }

    public void leaveHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        if (!this.interactionLocker.tryLock(player)) {
            return;
        }

        PlayerProfile profile = this.playerProfileRepository.getById(player.getUniqueId()).orElseThrow();
        this.leaveStrategy.leaveHeroSelection(profile.id())
                .whenCompleteAsync((unused, throwable) -> this.taskService.newSyncTask(() -> {
                    this.interactionLocker.unlock(player);
                    if (throwable != null) {
                        LOGGER.error("Error while processing leave hero selection for player {}", player.getUniqueId(), throwable);
                        return;
                    }
                    this.leaveSelection(player);
                }).execute());
    }

    public void memberLeaveSelection(@NotNull Player target, @NotNull PlayerProfile member) {
        Preconditions.checkNotNull(target);
        Preconditions.checkArgument(target.isConnected());
        Preconditions.checkNotNull(member);

        this.heroSelectionMessageSender.sendMessage(
                target,
                new LeaveSuccessMessage(member)
        );

        this.leaveSelection(target);
    }

    private void leaveSelection(@NotNull Player player) {
        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
        this.menuService.closeMenu(player);
        this.hotbarService.giveHotbar(player, this.hotbar);
    }
}

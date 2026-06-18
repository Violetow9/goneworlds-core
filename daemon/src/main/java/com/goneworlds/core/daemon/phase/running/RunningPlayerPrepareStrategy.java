package com.goneworlds.core.daemon.phase.running;

import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.daemon.kit.KitDistributionService;
import com.goneworlds.core.daemon.passive.PassiveService;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerPrepareStrategy;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@Singleton
public class RunningPlayerPrepareStrategy implements GamePlayerPrepareStrategy {
    private final MenuService menuService;
    private final KitDistributionService kitDistributionService;
    private final PassiveService passiveService;

    @Inject
    public RunningPlayerPrepareStrategy(
            MenuService menuService,
            KitDistributionService kitDistributionService,
            PassiveService passiveService
    ) {
        this.menuService = menuService;
        this.kitDistributionService = kitDistributionService;
        this.passiveService = passiveService;
    }

    @Override
    public void preparePlayer(@NotNull Player player, @NotNull GamePlayer gamePlayer) {
        this.menuService.closeMenu(player);

        player.setVelocity(player.getVelocity().zero());
        player.setWalkSpeed(0.2f);
        player.setGameMode(GameMode.SURVIVAL);
        player.setCollidable(false);
        player.setFallDistance(0);
        player.clearActivePotionEffects();

        this.kitDistributionService.distributeKit(player, gamePlayer.hero());
        this.passiveService.applyPassive(gamePlayer);
    }
}

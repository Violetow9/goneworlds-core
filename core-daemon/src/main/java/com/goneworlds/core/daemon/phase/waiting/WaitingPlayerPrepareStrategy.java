package com.goneworlds.core.daemon.phase.waiting;

import com.goneworlds.core.daemon.phase.waiting.teleportation.WaitingTeleportationService;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerPrepareStrategy;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import io.papermc.paper.entity.LookAnchor;
import io.papermc.paper.math.Position;
import org.bukkit.GameMode;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

@Singleton
public class WaitingPlayerPrepareStrategy implements GamePlayerPrepareStrategy {
    private final WaitingTeleportationService waitingTeleportationService;
    private final Scoreboard scoreboard;

    @Inject
    public WaitingPlayerPrepareStrategy(
            WaitingTeleportationService waitingTeleportationService,
            Scoreboard scoreboard
    ) {
        this.waitingTeleportationService = waitingTeleportationService;
        this.scoreboard = scoreboard;
    }

    @Override
    public void preparePlayer(@NotNull Player player, @NotNull GamePlayer gamePlayer) {
        AttributeInstance maxHealthAttribute = player.getAttribute(Attribute.MAX_HEALTH);
        Preconditions.checkNotNull(maxHealthAttribute);

        player.getInventory().clear();
        player.getInventory().setArmorContents(new ItemStack[0]);
        player.setWalkSpeed(0.3f);
        maxHealthAttribute.setBaseValue(40);
        player.setHealth(40);
        player.setFoodLevel(20);
        player.setSaturation(20);
        player.setFireTicks(0);
        player.setExp(0);
        player.setLevel(0);
        player.setTotalExperience(0);
        player.setAllowFlight(false);
        player.setFlying(false);
        player.setGameMode(GameMode.ADVENTURE);
        player.clearActivePotionEffects();
        player.clearTitle();
        player.lookAt(Position.BLOCK_ZERO, LookAnchor.EYES);

        player.setScoreboard(this.scoreboard);

        this.waitingTeleportationService.teleportToSpawn(player.getUniqueId());
    }
}

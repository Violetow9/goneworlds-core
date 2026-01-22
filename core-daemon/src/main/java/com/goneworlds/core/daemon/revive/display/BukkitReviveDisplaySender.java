package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerService;
import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.List;

/**
 * Created by Violetow9 on 19/02/2025
 */

@Singleton
public class BukkitReviveDisplaySender implements ReviveDisplaySender {
    private final Plugin plugin;
    private final PlayerAdapter playerAdapter;
    private final TeamService teamService;
    private final GamePlayerService gamePlayerService;
    private final ReviveEntryRepository reviveEntryRepository;
    private final ReviveDisplayConfig reviveDisplayConfig;

    @Inject
    public BukkitReviveDisplaySender(
            Plugin plugin,
            PlayerAdapter playerAdapter,
            TeamService teamService,
            GamePlayerService gamePlayerService,
            ReviveEntryRepository reviveEntryRepository,
            ReviveDisplayConfig reviveDisplayConfig
    ) {
        this.plugin = plugin;
        this.playerAdapter = playerAdapter;
        this.teamService = teamService;
        this.gamePlayerService = gamePlayerService;
        this.reviveEntryRepository = reviveEntryRepository;
        this.reviveDisplayConfig = reviveDisplayConfig;
    }

    @Override
    public @NotNull ReviveDisplayEntry sendDisplay(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {

    }

    private @NotNull List<Location> getDisplayLocations(
            @NotNull ReviveDisplayConfig reviveDisplayConfig,
            @NotNull Location location,
            int numberDisplays
    ) {
        Location base = location.clone();
        Vector direction = base.getDirection().clone().setY(0).normalize();
        Vector right = direction.clone().crossProduct(new Vector(0, 1, 0)).normalize();

        if (numberDisplays == 1) {
            Location displayLocation = base.clone()
                    .add(direction.multiply(reviveDisplayConfig.distanceForward()))
                    .add(0, reviveDisplayConfig.verticalOffset(), 0);
            return Collections.singletonList(displayLocation);
        }

        if (numberDisplays == 2) {
            Location leftDisplay = base.clone()
                    .add(direction.clone().multiply(reviveDisplayConfig.distanceForward()))
                    .add(right.clone().multiply(-reviveDisplayConfig.lateralOffset()))
                    .add(0, reviveDisplayConfig.verticalOffset(), 0);
            Location rightDisplay = base.clone()
                    .add(direction.clone().multiply(reviveDisplayConfig.distanceForward()))
                    .add(right.clone().multiply(reviveDisplayConfig.lateralOffset()))
                    .add(0, reviveDisplayConfig.verticalOffset(), 0);
            return List.of(leftDisplay, rightDisplay);
        }

        return List.of();
    }

}

package com.goneworlds.core.daemon.phase.running.revive.display;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.phase.running.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.phase.running.revive.area.ReviveArea;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerService;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Display;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;

import java.util.*;

/**
 * Created by Violetow9 on 19/02/2025
 */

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
    public @NotNull ReviveDisplayEntry sendDisplay(
            @NotNull ReviveArea area,
            @NotNull UUID playerId
    ) {
        Player player = this.playerAdapter.fromUuid(playerId).orElse(null);
        if (player == null || !player.isConnected()) {
            throw new IllegalStateException("Cannot send revive display to offline player");
        }

        GamePlayer gamePlayer = this.gamePlayerService.getById(playerId)
                .orElse(null);
        if (gamePlayer == null) {
            throw new IllegalStateException("Cannot send revive display to player not in a team");
        }

        Map<UUID, ReviveDisplay> displays = new HashMap<>();

        Team team = this.teamService.findTeamByPlayerId(playerId).orElse(null);
        if (team == null) {
            throw new IllegalStateException("Cannot send revive display to player not in a team");
        }
        List<GamePlayer> targets = team.players()
                .except(Set.of(playerId))
                .dead()
                .online()
                .toList();

        Location location = player.getEyeLocation();
        TextDisplay reviveTextDisplay = location.getWorld().spawn(location, TextDisplay.class, textDisplay -> {
            textDisplay.text(targets.isEmpty() ?
                    Component.text("All of your teammates are alive!", NamedTextColor.GREEN) :
                    Component.text("Which player would you like to revive?", NamedTextColor.WHITE));
            textDisplay.setBillboard(Display.Billboard.VERTICAL);
            textDisplay.setPersistent(true);
            textDisplay.setVisibleByDefault(false);
        });

        displays.put(reviveTextDisplay.getUniqueId(), new ReviveDisplay(
                new NoReviveDisplayClickHandler(),
                new BukkitReviveDisplayRemoveHandler(reviveTextDisplay))
        );

        int i = 0;
        for (Location displayLocation : getDisplayLocations(this.reviveDisplayConfig, location, targets.size())) {
            GamePlayer target = targets.get(i++);

            ItemDisplay reviveItemDisplay = displayLocation.getWorld().spawn(displayLocation, ItemDisplay.class, itemDisplay -> {
                ItemStack head = new ItemStack(Material.PLAYER_HEAD);
                head.editMeta(SkullMeta.class, skullMeta -> {
                    PlayerProfile profile = Bukkit.createProfile(target.id());
                    profile.setProperty(new ProfileProperty(
                            "texture",
                            "ewogICJ0aW1lc3RhbXAiIDogMTczOTQwMjUzNDMxNywKICAicHJvZmlsZUlkIiA6ICIxZmM4ZDJiNDJjM2U0MDZkYmFhMGEzMDQ1MTY0NTk1YyIsCiAgInByb2ZpbGVOYW1lIiA6ICJuZW1lbmVtcyIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9lZWQ1MDkyMmI1OThkMDcxYWNhMjhiZmQxYjg5Nzg3YjQ3YzgxN2ZhODA3ODY2YWM0YTI5ZGE1NGUxMmEwYTIwIgogICAgfQogIH0KfQ",
                            "IOVTXF2IhNy2eduXNTANNswh82ZgPBzUoluOlRFF5EqcGiqjKkYOxGnyLSwrt2utRYWOzWxyzAmUoZjVHLYOKD8hjcSeRSYLGPuUEulz66fCmcMMUai2yuH0SetjodgC3XjgWajoTqJIs5tQvmcEFyzhLFftpOfeV"
                    ));
                    skullMeta.setPlayerProfile(profile);
                });
                itemDisplay.setItemStack(head);
                itemDisplay.setBillboard(Display.Billboard.VERTICAL);
                itemDisplay.setPersistent(true);
                itemDisplay.setVisibleByDefault(false);
                itemDisplay.getPersistentDataContainer().set(
                        new NamespacedKey(this.plugin, "reviveInitiator"),
                        PersistentDataType.STRING,
                        playerId.toString()
                );
                itemDisplay.getPersistentDataContainer().set(
                        new NamespacedKey(this.plugin, "reviveTarget"),
                        PersistentDataType.STRING,
                        target.id().toString()
                );
            });

            ReviveDisplayRemoveHandler removeHandler = new BukkitReviveDisplayRemoveHandler(reviveItemDisplay);
            ReviveDisplayClickHandler clickHandler = new ReviveDisplaySelectionClickHandler(
                    this.reviveEntryRepository,
                    area,
                    target,
                    removeHandler
            );
            displays.put(reviveItemDisplay.getUniqueId(), new ReviveDisplay(clickHandler, removeHandler));
        }

        return new ReviveDisplayEntry(gamePlayer, displays);
    }

    private @NotNull List<Location> getDisplayLocations(@NotNull ReviveDisplayConfig reviveDisplayConfig,
                                                        @NotNull Location location,
                                                        int numberDisplays) {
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

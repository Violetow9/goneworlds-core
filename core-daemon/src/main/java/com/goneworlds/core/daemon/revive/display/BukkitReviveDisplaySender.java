package com.goneworlds.core.daemon.revive.display;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerService;
import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.minecraft.util.Brightness;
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

@Singleton
public class BukkitReviveDisplaySender implements ReviveDisplaySender {
    private static final String DEFAULT_TEXTURE = "ewogICJ0aW1lc3RhbXAiIDogMTczOTQwMjUzNDMxNywKICAicHJvZmlsZUlkIiA6ICIxZmM4ZDJiNDJjM2U0MDZkYmFhMGEzMDQ1MTY0NTk1YyIsCiAgInByb2ZpbGVOYW1lIiA6ICJuZW1lbmVtcyIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9lZWQ1MDkyMmI1OThkMDcxYWNhMjhiZmQxYjg5Nzg3YjQ3YzgxN2ZhODA3ODY2YWM0YTI5ZGE1NGUxMmEwYTIwIgogICAgfQogIH0KfQ";
    private static final String DEFAULT_SIGNATURE = "IOVTXF2IhNy2eduXNTANNswh82ZgPBzUoluOlRFF5EqcGiqjKkYOxGnyLSwrt2utRYWOzWxyzAmUoZjVHLYOKD8hjcSeRSYLGPuUEulz66fCmcMMUai2yuH0SetjodgC3XjgWajoTqJIs5tQvmcEFyzhLFftpOfeV";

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
        UUID playerId = gamePlayer.id();
        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        Team team = this.teamService.findTeamByPlayerId(playerId).orElseThrow();

        List<GamePlayer> targets = team.players().except(playerId).dead().online().toList();
        Location eyeLocation = player.getEyeLocation();

        // 1. Create title TextDisplay
        ReviveDisplay titleReviveDisplay = createTitleDisplay(eyeLocation, targets);

        // 2. Create displays for each dead teammate
        Map<UUID, ReviveDisplay> teammateDisplays = new HashMap<>();
        List<Location> locations = getDisplayLocations(this.reviveDisplayConfig, eyeLocation, targets.size());

        for (int i = 0; i < targets.size(); i++) {
            GamePlayer target = targets.get(i);
            Location loc = locations.get(i);

            ReviveDisplay teammateDisplay = createTeammateDisplay(area, loc, target, playerId);
            teammateDisplays.put(target.id(), teammateDisplay);
        }

        return new ReviveDisplayEntry(gamePlayer, titleReviveDisplay, teammateDisplays);
    }

    private @NotNull ReviveDisplay createTitleDisplay(@NotNull Location eyeLocation, @NotNull List<GamePlayer> targets) {
        Location titleLocation = eyeLocation.clone()
                .add(eyeLocation.getDirection().clone().setY(0).normalize()
                        .multiply(this.reviveDisplayConfig.distanceForward()))
                .add(0, this.reviveDisplayConfig.verticalOffset() + 0.5, 0);

        TextDisplay titleDisplay = titleLocation.getWorld().spawn(titleLocation, TextDisplay.class, textDisplay -> {
            ReviveDisplayUtil.setDisplayTitle(textDisplay, targets);
            textDisplay.setBillboard(Display.Billboard.VERTICAL);
            textDisplay.setPersistent(false);
            textDisplay.setVisibleByDefault(true);
            textDisplay.setSeeThrough(true);
            textDisplay.setViewRange(10);
            textDisplay.setAlignment(TextDisplay.TextAlignment.CENTER);
            textDisplay.setBrightness(new Display.Brightness(Brightness.FULL_BRIGHT.block(), Brightness.FULL_BRIGHT.sky()));
            textDisplay.setGravity(false);
        });

        return new ReviveDisplay(
                titleDisplay,
                new NoOpReviveDisplayClickHandler(),
                new BukkitReviveDisplayRemoveHandler(titleDisplay)
        );
    }

    private @NotNull ReviveDisplay createTeammateDisplay(
            @NotNull ReviveArea area,
            @NotNull Location location,
            @NotNull GamePlayer target,
            @NotNull UUID initiatorId
    ) {
        // Create name display above the head
        Location nameLocation = location.clone().add(0, 0.4, 0);
        TextDisplay nameDisplay = nameLocation.getWorld().spawn(nameLocation, TextDisplay.class, textDisplay -> {
            textDisplay.text(Component.text(target.name(), NamedTextColor.WHITE));
            textDisplay.setBillboard(Display.Billboard.VERTICAL);
            textDisplay.setPersistent(false);
            textDisplay.setVisibleByDefault(true);
            textDisplay.setSeeThrough(true);
            textDisplay.setViewRange(10);
            textDisplay.setAlignment(TextDisplay.TextAlignment.CENTER);
            textDisplay.setBrightness(new Display.Brightness(Brightness.FULL_BRIGHT.block(), Brightness.FULL_BRIGHT.sky()));
            textDisplay.setGravity(false);
        });

        // Create head ItemDisplay
        ItemDisplay headDisplay = location.getWorld().spawn(location, ItemDisplay.class, itemDisplay -> {
            ItemStack head = ItemStack.of(Material.PLAYER_HEAD);
            head.editMeta(SkullMeta.class, skullMeta -> {
                PlayerProfile profile = Bukkit.createProfile(target.id());
                profile.setProperty(new ProfileProperty("texture", DEFAULT_TEXTURE, DEFAULT_SIGNATURE));
                skullMeta.setPlayerProfile(profile);
            });
            itemDisplay.setItemStack(head);
            itemDisplay.setBillboard(Display.Billboard.VERTICAL);
            itemDisplay.setPersistent(false);
            itemDisplay.setVisibleByDefault(true);
            itemDisplay.getPersistentDataContainer().set(
                    new NamespacedKey(this.plugin, "reviveInitiator"),
                    PersistentDataType.STRING,
                    initiatorId.toString()
            );
            itemDisplay.getPersistentDataContainer().set(
                    new NamespacedKey(this.plugin, "reviveTarget"),
                    PersistentDataType.STRING,
                    target.id().toString()
            );
            itemDisplay.setGravity(false);
        });

        // Create composite remove handler that removes both displays
        ReviveDisplayRemoveHandler removeHandler = () -> {
            nameDisplay.remove();
            headDisplay.remove();
        };

        ReviveDisplayClickHandler clickHandler = new ReviveDisplaySelectionClickHandler(
                this.reviveEntryRepository,
                area,
                target
        );

        return new ReviveDisplay(headDisplay, clickHandler, removeHandler);
    }

    private @NotNull List<Location> getDisplayLocations(
            @NotNull ReviveDisplayConfig reviveDisplayConfig,
            @NotNull Location location,
            int numberDisplays
    ) {
        Location base = location.clone();
        Vector direction = base.getDirection().clone().setY(0).normalize();
        Vector right = direction.clone().crossProduct(new Vector(0, 1, 0)).normalize();

        if (numberDisplays == 0) {
            return Collections.emptyList();
        }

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

        // For 3+ displays, spread them evenly
        List<Location> locations = new ArrayList<>();
        double totalWidth = (numberDisplays - 1) * reviveDisplayConfig.lateralOffset();
        double startOffset = -totalWidth / 2;

        for (int i = 0; i < numberDisplays; i++) {
            double lateralOffset = startOffset + (i * reviveDisplayConfig.lateralOffset());
            Location displayLocation = base.clone()
                    .add(direction.clone().multiply(reviveDisplayConfig.distanceForward()))
                    .add(right.clone().multiply(lateralOffset))
                    .add(0, reviveDisplayConfig.verticalOffset(), 0);
            locations.add(displayLocation);
        }

        return locations;
    }
}

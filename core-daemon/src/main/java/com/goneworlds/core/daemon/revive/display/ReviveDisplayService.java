package com.goneworlds.core.daemon.revive.display;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.team.Team;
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
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class ReviveDisplayService {

    public void showReviveDisplay(@NotNull GamePlayer gamePlayer, @NotNull ReviveArea area) {
        UUID playerId = gamePlayer.id();
        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        Team team = this.teamService.findTeamByPlayerId(playerId).orElseThrow();

        Map<UUID, ReviveDisplay> displays = new HashMap<>();
        List<GamePlayer> targets = team.players().except(Set.of(playerId)).dead().online().toList();

        Location location = player.getEyeLocation();

        TextDisplay reviveTextDisplay = location.getWorld().spawn(location, TextDisplay.class, textDisplay -> {
            ReviveDisplayUtil.setDisplayTitle(textDisplay, targets);
            textDisplay.setBillboard(Display.Billboard.VERTICAL);
            textDisplay.setPersistent(true);
            textDisplay.setVisibleByDefault(true);
            textDisplay.setSeeThrough(true);
            textDisplay.setViewRange(10);
            textDisplay.setAlignment(TextDisplay.TextAlignment.CENTER);
            textDisplay.setBrightness(new Display.Brightness(Brightness.FULL_BRIGHT.block(), Brightness.FULL_BRIGHT.sky()));
            textDisplay.setGravity(false);
        });

        displays.put(reviveTextDisplay.getUniqueId(), new ReviveDisplay(
                reviveTextDisplay,
                new NoReviveDisplayClickHandler(),
                new BukkitReviveDisplayRemoveHandler(reviveTextDisplay))
        );

        int i = 0;
        for (Location displayLocation : getDisplayLocations(this.reviveDisplayConfig, location, targets.size())) {
            GamePlayer target = targets.get(i++);

            ItemDisplay reviveItemDisplay = displayLocation.getWorld().spawn(displayLocation, ItemDisplay.class, itemDisplay -> {
                ItemStack head = ItemStack.of(Material.PLAYER_HEAD);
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

    public void removeReviveDisplay(@NotNull ReviveDisplayEntry entry) {

    }

    public void removeTeammateDisplay(@NotNull ReviveDisplayEntry entry, @NotNull UUID teammateId) {
        ReviveDisplay display = entry.teammateDisplays().get(teammateId);
        display.removeHandler().handleRemove();

        entry.removeTeammateDisplay(teammateId);
    }

}

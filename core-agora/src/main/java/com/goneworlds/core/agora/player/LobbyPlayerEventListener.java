package com.goneworlds.core.agora.player;

import com.destroystokyo.paper.event.player.PlayerAdvancementCriterionGrantEvent;
import com.destroystokyo.paper.event.player.PlayerPickupExperienceEvent;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.inject.Inject;
import io.papermc.paper.dialog.Dialog;
import io.papermc.paper.dialog.DialogResponseView;
import io.papermc.paper.registry.data.dialog.ActionButton;
import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.action.DialogAction;
import io.papermc.paper.registry.data.dialog.action.DialogActionCallback;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.type.DialogType;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickCallback;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.entity.EntityPortalEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.*;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;

/**
 * Created by Violetow9 (Paquito) on 07/05/2024
 */

public class LobbyPlayerEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(LobbyPlayerEventListener.class);

    private final Plugin plugin;
    private final TaskService taskService;
    private final HotbarService hotbarService;
    private final Hotbar hotbar;

    @Inject
    public LobbyPlayerEventListener(
            Plugin plugin,
            TaskService taskService,
            HotbarService hotbarService,
            @LobbyPlayerBinding Hotbar hotbar
    ) {
        this.plugin = plugin;
        this.taskService = taskService;
        this.hotbarService = hotbarService;
        this.hotbar = hotbar;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        event.joinMessage(null);

        Player player = event.getPlayer();
        Dialog dialog = Dialog.create(builder -> builder.empty()
                .base(DialogBase.builder(Component.text("Configure your new experience value"))
                        .inputs(List.of(
                                DialogInput.numberRange("level", Component.text("Level", NamedTextColor.GREEN), 0f, 100f)
                                        .step(1f)
                                        .initial(0f)
                                        .width(300)
                                        .build(),
                                DialogInput.numberRange("experience", Component.text("Experience", NamedTextColor.GREEN), 0f, 100f)
                                        .step(1f)
                                        .initial(0f)
                                        .labelFormat("%s: %s percent to the next level")
                                        .width(300)
                                        .build()
                        ))
                        .build()
                )
                .type(DialogType.confirmation(
                        ActionButton.create(
                                Component.text("Confirm", TextColor.color(0xAEFFC1)),
                                Component.text("Click to confirm your input."),
                                100,
                                DialogAction.customClick(Key.key("papermc:user_input/confirm"), null)
                        ),
                        ActionButton.create(
                                Component.text("Discard", TextColor.color(0xFFA0B1)),
                                Component.text("Click to discard your input."),
                                100,
                                null // If we set the action to null, it doesn't do anything and closes the dialog
                        )
                ))
        );
        ActionButton button = ActionButton.create(
                Component.text(member),                             // texte du bouton
                Component.text("Clique pour gérer " + member),     // description infobulle
                160,                                               // largeur (px)
                DialogAction.customClick(new DialogActionCallback() {
                    @Override
                    public void accept(DialogResponseView dialogResponseView, Audience audience) {
                        
                    }
                }, ClickCallback.Options.builder()
                        .uses(1)
                        .lifetime(Duration.ofDays(12))
                        .build())
        );
        player.showDialog(dialog);

        /*
        PlayerProfile playerProfile = player.getPlayerProfile();

        LOGGER.info("Before setting properties");
        for (ProfileProperty property : playerProfile.getProperties()) {
            LOGGER.info("Property: {}", property.getName());
            LOGGER.info("Value: {}", property.getValue());
            LOGGER.info("Signature: {}", property.getSignature());
        }

        playerProfile.setProperty(new ProfileProperty(
                "textures",
                "ewogICJ0aW1lc3RhbXAiIDogMTczOTQwMjUzNDMxNywKICAicHJvZmlsZUlkIiA6ICIxZmM4ZDJiNDJjM2U0MDZkYmFhMGEzMDQ1MTY0NTk1YyIsCiAgInByb2ZpbGVOYW1lIiA6ICJuZW1lbmVtcyIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9lZWQ1MDkyMmI1OThkMDcxYWNhMjhiZmQxYjg5Nzg3YjQ3YzgxN2ZhODA3ODY2YWM0YTI5ZGE1NGUxMmEwYTIwIgogICAgfQogIH0KfQ==",
                "IOVTXF2IhNy2eduXNTANNswh82ZgPBzUoluOlRFF5EqcGiqjKkYOxGnyLSwrt2utRYWOzWxyzAmUoZjVHLYOKD8hjcSeRSYLGPuUEulz66fCmcMMUai2yuH0SetjodgC3XjgWajoTqJIs5tQvmcEFyzhLFftpOfeV/oo4iWHABd5/yyplGMSSGnCWl6rgWiGzYAkLjSQnNRz3ZZyIJBWizuXWfV5wLpVRyycOtCE2yM5DoEcl1c9h02CLsMGCkmOs7mg+IUSNKjjJY4gXvGfzycjra/uZ161A+oiDmnfjoM1zNFNVGVDULU6lIDJaisa4G8nvTVwMa+aLSdyrMYbBChlVY7IAytr+eteVvgI5xIDokPgcjE6NEoE2tqQ/QV0k9vePqpsrNWBbGo0KN70H2saVwDlXwa6v3pMsTsIi97HIVVn/hFmaJoTvDUuYJ6i6gXHAr6HGRuupNmeZlVotOQNFS86zljlEql3j54WYU8O2q/WhEcHDTJ+gnA+/VgvyB9b/hhQvVI5NkJL2UC9FwDytFe9jX/LFij8ajo8ZTxY6yXbx6dhB2GuQSpBgDbLMzFZN14Iu7pLyWZ+uJF8Ee9oGUJM0z9ay19HdTkVdZGoDA65EQEkU9V1sNH8PYAd/KR9PDQPbpIzesKVXoGEvy3l/Z0/zstRUD75FcvrOHo="
        ));

        player.setPlayerProfile(playerProfile);

        LOGGER.info("After setting properties");
        for (ProfileProperty property : playerProfile.getProperties()) {
            LOGGER.info("Property: {}", property.getName());
            LOGGER.info("Value: {}", property.getValue());
            LOGGER.info("Signature: {}", property.getSignature());
        }

        this.taskService.newSyncDelayedTask(() -> {
            CraftPlayer craftPlayer = (CraftPlayer) player;
            ServerPlayer serverPlayer = craftPlayer.getHandle();

            // Créer le paquet pour retirer le joueur (listed = false)
            ClientboundPlayerInfoUpdatePacket removePacket =
                    ClientboundPlayerInfoUpdatePacket.updateListed(serverPlayer.getUUID(), false);

            // Envoyer le paquet "remove" à tous les joueurs en ligne, sauf le joueur lui-même
            this.plugin.getServer().getOnlinePlayers().forEach(online -> {
                if (!online.equals(player)) {
                    LOGGER.info("Sending remove packet to {}", online.getName());
                    CraftPlayer onlineCraft = (CraftPlayer) online;
                    onlineCraft.getHandle().connection.send(removePacket);
                }
            });
        }, 20).execute();

        this.taskService.newSyncDelayedTask(() -> {
            CraftPlayer craftPlayer = (CraftPlayer) player;
            ServerPlayer serverPlayer = craftPlayer.getHandle();

            // IMPORTANT : Utiliser l'action ADD_PLAYER pour réinsérer le joueur
            ClientboundPlayerInfoUpdatePacket addPacket =
                    new ClientboundPlayerInfoUpdatePacket(ClientboundPlayerInfoUpdatePacket.Action.ADD_PLAYER, serverPlayer);

            plugin.getServer().getOnlinePlayers().forEach(online -> {
                if (!online.equals(player)) {
                    LOGGER.info("Sending add packet to {}", online.getName());
                    CraftPlayer onlineCraft = (CraftPlayer) online;
                    onlineCraft.getHandle().connection.send(addPacket);
                }
            });
        }, 60).execute();

        /*
        new BukkitRunnable() {
            @Override
            public void run() {
                CraftPlayer joiningCraft = (CraftPlayer) player;
                ServerPlayer joiningServerPlayer = joiningCraft.getHandle();
                // Créer un paquet complet d'initialisation pour le nouveau joueur
                ClientboundPlayerInfoUpdatePacket addPacket =
                        ClientboundPlayerInfoUpdatePacket.createSinglePlayerInitializing(joiningServerPlayer, true);
                // Envoyer ce paquet à tous les joueurs déjà connectés
                for (Player online : Bukkit.getOnlinePlayers()) {
                    if (!online.equals(player)) {
                        LOGGER.info("Sending ADD_PLAYER packet for {} to {}", player.getName(), online.getName());
                        CraftPlayer onlineCraft = (CraftPlayer) online;
                        onlineCraft.getHandle().connection.send(addPacket);
                    }
                }
            }
        }.runTaskLater(this.plugin, 1L);

        new BukkitRunnable() {
            @Override
            public void run() {
                CraftPlayer joiningCraft = (CraftPlayer) player;
                // Pour chaque joueur déjà connecté, envoyer un paquet d'initialisation complet au nouveau joueur
                for (Player online : Bukkit.getOnlinePlayers()) {
                    if (!online.equals(player)) {
                        CraftPlayer onlineCraft = (CraftPlayer) online;
                        ServerPlayer onlineServerPlayer = onlineCraft.getHandle();
                        ClientboundPlayerInfoUpdatePacket addPacket =
                                ClientboundPlayerInfoUpdatePacket.createSinglePlayerInitializing(onlineServerPlayer, true);
                        LOGGER.info("Sending ADD_PLAYER packet for {} to {}", online.getName(), player.getName());
                        joiningCraft.getHandle().connection.send(addPacket);
                    }
                }
            }
        }.runTaskLater(this.plugin, 2L);

         */

        player.setGameMode(GameMode.ADVENTURE);
        player.setWalkSpeed(0.3F);
        player.setCustomNameVisible(true);
        player.setCollidable(false);

        Component header = Component.text("Welcome to the server!", NamedTextColor.GREEN);
        Component footer = Component.text("PLAY.GONEWORLDS.COM", NamedTextColor.WHITE).decorate(TextDecoration.BOLD)
                .append(Component.space())
                .append(Component.text("-", NamedTextColor.DARK_GRAY))
                .append(Component.space())
                .append(Component.text("1.20.4", NamedTextColor.GREEN))
                .append(Component.space())
                .append(Component.text("-", NamedTextColor.DARK_GRAY))
                .append(Component.space())
                .append(Component.text("Lobby", NamedTextColor.GREEN))
                .append(Component.space())
                .append(Component.text("-", NamedTextColor.DARK_GRAY))
                .append(Component.space())
                .append(Component.text("Online: " + this.plugin.getServer().getOnlinePlayers().size(), NamedTextColor.GREEN));

        for (Player onlinePlayer : this.plugin.getServer().getOnlinePlayers()) {
            onlinePlayer.sendPlayerListHeaderAndFooter(header, footer);
        }

        this.hotbarService.giveHotbar(player, this.hotbar);
        World world = this.plugin.getServer().getWorlds().getFirst();
        Location spawnLocation = world.getSpawnLocation();
        player.teleportAsync(spawnLocation, PlayerTeleportEvent.TeleportCause.PLUGIN);

        /*
        TextDisplay display = world.spawn(spawnLocation, TextDisplay.class, entity -> {
            entity.setPersistent(false);
            entity.setInvulnerable(true);
            entity.text(Component.text("Gang", NamedTextColor.GREEN));
            entity.setBillboard(Display.Billboard.VERTICAL);
            entity.setShadowRadius(0.0f);
            entity.setShadowStrength(0.0f);
            entity.setViewRange(32f);
        });

        Transformation transformation = new Transformation(
                new Vector3f(0f, 3f, 0f),
                new Quaternionf(0f, 0f, 0f, 1f),
                new Vector3f(1f, 1f, 1f),
                new Quaternionf(0f, 0f, 0f, 1f)
        );
        display.setTransformation(transformation);

        player.teleportAsync(spawnLocation)
                .thenAccept(success -> {
                    if (!success) {
                        return;
                    }
                    this.taskService.newSyncTask(() -> player.addPassenger(display)).execute();
                });

         */
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        event.quitMessage(null);
    }

    @EventHandler
    public void onSwapItem(PlayerSwapHandItemsEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onDamage(EntityDamageEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onFoodLevelChange(FoodLevelChangeEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onBucketEmpty(PlayerBucketEmptyEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onBucketFill(PlayerBucketFillEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onBucketEntity(PlayerBucketEntityEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onPortal(EntityPortalEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onPickupAttempt(PlayerAttemptPickupItemEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onPickup(EntityPickupItemEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onPickupExp(PlayerPickupExperienceEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onPickupArrow(PlayerPickupArrowEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onBedEnter(PlayerBedEnterEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onAdvancement(PlayerAdvancementCriterionGrantEvent event) {
        event.setCancelled(true);
    }
}

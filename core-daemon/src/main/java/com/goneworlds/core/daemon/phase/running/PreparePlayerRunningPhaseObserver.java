package com.goneworlds.core.daemon.phase.running;

import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.team.Team;
import com.goneworlds.core.daemon.team.TeamService;
import com.goneworlds.core.daemon.team.TeamSpawnRepository;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

/**
 * Created by Violetow9 on 5/27/25
 */

@Singleton
public class PreparePlayerRunningPhaseObserver implements PhaseObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(PreparePlayerRunningPhaseObserver.class);

    private final PlayerAdapter playerAdapter;
    private final MenuService menuService;
    private final TeamService teamService;
    private final TeamSpawnRepository teamSpawnRepository;

    @Inject
    public PreparePlayerRunningPhaseObserver(
            PlayerAdapter playerAdapter,
            MenuService menuService,
            TeamService teamService,
            TeamSpawnRepository teamSpawnRepository
    ) {
        this.playerAdapter = playerAdapter;
        this.menuService = menuService;
        this.teamService = teamService;
        this.teamSpawnRepository = teamSpawnRepository;
    }

    @Override
    public void onStart() {
        for (Team team : this.teamService.getTeams().alive()) {
            Location spawnLocation = this.teamSpawnRepository
                    .spawn(team.id())
                    .orElse(null);
            if (spawnLocation == null) {
                LOGGER.warn("Spawn location not found for team {}", team);
                continue;
            }

            for (GamePlayer gamePlayer : team.players().online()) {
                Player player = this.playerAdapter.fromUuid(gamePlayer.id()).orElse(null);
                if (player == null) {
                    LOGGER.warn("Player not found for team player {}", gamePlayer);
                    continue;
                }

                this.menuService.closeMenu(player);

                player.setVelocity(player.getVelocity().zero());
                player.setWalkSpeed(0.2f);
                player.teleportAsync(spawnLocation);
                player.setGameMode(GameMode.SURVIVAL);
                player.setCollidable(false);
                player.setFallDistance(0);
                player.clearActivePotionEffects();

                player.getInventory().setHelmet(new ItemStack(Material.NETHERITE_HELMET));
                player.getInventory().setChestplate(new ItemStack(Material.NETHERITE_CHESTPLATE));
                player.getInventory().setLeggings(new ItemStack(Material.NETHERITE_LEGGINGS));
                player.getInventory().setBoots(new ItemStack(Material.NETHERITE_BOOTS));

                ItemStack itemStack = new ItemStack(Material.DIAMOND_PICKAXE);
                ItemMeta itemMeta = itemStack.getItemMeta();
                itemMeta.setUnbreakable(true);
                itemMeta.addAttributeModifier(Attribute.BLOCK_BREAK_SPEED, new AttributeModifier(
                        Objects.requireNonNull(NamespacedKey.fromString("custom_speed")),
                        10,
                        AttributeModifier.Operation.ADD_NUMBER
                ));
                itemStack.setItemMeta(itemMeta);
//                ItemMeta itemMeta = itemStack.getItemMeta();
//                AttributeModifier speedModifier = new AttributeModifier(UUID.randomUUID(), "custom_speed", -1, AttributeModifier.Operation.ADD_NUMBER);
//                AttributeModifier damageModifier = new AttributeModifier(UUID.randomUUID(), "custom_damage", -1, AttributeModifier.Operation.ADD_NUMBER);
//                itemMeta.addAttributeModifier(Attribute.GENERIC_ATTACK_SPEED, speedModifier);
//                itemMeta.addAttributeModifier(Attribute.GENERIC_ATTACK_DAMAGE, damageModifier);
//                itemStack.setItemMeta(itemMeta);

                player.getInventory().addItem(itemStack);
            }
        }
    }

    @Override
    public void onEnd() {

    }
}

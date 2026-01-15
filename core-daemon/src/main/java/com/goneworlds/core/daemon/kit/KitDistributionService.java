package com.goneworlds.core.daemon.kit;

import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.hero.HeroService;
import com.goneworlds.core.daemon.kit.identity.KitItemIdentityService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

@Singleton
public class KitDistributionService {
    private static final Logger LOGGER = LoggerFactory.getLogger(KitDistributionService.class);

    private final KitService kitService;
    private final HeroService heroService;
    private final KitItemIdentityService kitItemIdentityService;

    @Inject
    public KitDistributionService(
            KitService kitService,
            HeroService heroService,
            KitItemIdentityService kitItemIdentityService
    ) {
        this.kitService = kitService;
        this.heroService = heroService;
        this.kitItemIdentityService = kitItemIdentityService;
    }

    public void distributeGameStartKit(@NotNull Player player, @NotNull String heroId) {
        Hero hero = this.heroService.findById(heroId).orElse(null);
        if (hero == null) {
            LOGGER.warn("Hero not found for id: {}", heroId);
            return;
        }

        Kit heroKit = this.kitService.findById(hero.kitId()).orElse(null);
        if (heroKit == null) {
            LOGGER.warn("Hero kit not found for id: {}", hero.kitId());
            return;
        }

        Kit baseKit = this.kitService.getBaseKit().orElse(null);

        player.getInventory().clear();

        // Apply hero armor
        applyArmor(player, heroKit);

        // Apply base kit items (pickaxe)
        if (baseKit != null) {
            applyKitItems(player, baseKit);
        }

        // Apply hero-specific items
        applyKitItems(player, heroKit);

        LOGGER.info("Distributed game start kit to player {} with hero {}", player.getName(), heroId);
    }

    public void distributeReviveKit(@NotNull Player player, @NotNull String heroId) {
        Hero hero = this.heroService.findById(heroId).orElse(null);
        if (hero == null) {
            LOGGER.warn("Hero not found for id: {}", heroId);
            return;
        }

        Kit heroKit = this.kitService.findById(hero.kitId()).orElse(null);
        if (heroKit == null) {
            LOGGER.warn("Hero kit not found for id: {}", hero.kitId());
            return;
        }

        Kit baseKit = this.kitService.getBaseKit().orElse(null);
        Kit reviveKit = this.kitService.getReviveKit().orElse(null);

        player.getInventory().clear();

        // Apply revive armor (weaker armor)
        if (reviveKit != null) {
            applyArmor(player, reviveKit);
        }

        // Apply base kit items (pickaxe)
        if (baseKit != null) {
            applyKitItems(player, baseKit);
        }

        // Apply hero-specific items
        applyKitItems(player, heroKit);

        LOGGER.info("Distributed revive kit to player {} with hero {}", player.getName(), heroId);
    }

    private void applyKitItems(@NotNull Player player, @NotNull Kit kit) {
        PlayerInventory inventory = player.getInventory();

        for (Map.Entry<Integer, KitItem> entry : kit.items().entrySet()) {
            int slot = entry.getKey();
            KitItem kitItem = entry.getValue();

            ItemStack item = kitItem.itemProvider().getItem();

            // Mark item with identity
            this.kitItemIdentityService.markAsKitItem(
                    item,
                    kit.id() + ":" + slot,
                    kitItem.droppable()
            );

            // Mark with ability ID if present
            if (kitItem.abilityId() != null) {
                this.kitItemIdentityService.markAsAbilityItem(item, kitItem.abilityId());
            }

            inventory.setItem(slot, item);
        }
    }

    private void applyArmor(@NotNull Player player, @NotNull Kit kit) {
        PlayerInventory inventory = player.getInventory();

        for (KitArmorSlot armorSlot : kit.armor()) {
            ItemStack item = armorSlot.itemProvider().getItem();

            switch (armorSlot.type()) {
                case HELMET -> inventory.setHelmet(item);
                case CHESTPLATE -> inventory.setChestplate(item);
                case LEGGINGS -> inventory.setLeggings(item);
                case BOOTS -> inventory.setBoots(item);
            }
        }
    }
}

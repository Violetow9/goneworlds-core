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

    public void distributeKit(@NotNull Player player, @NotNull Hero hero) {
        player.getInventory().clear();

        applyArmor(player, hero.kit());
        applyKitItems(player, hero.kit());

        LOGGER.info("Distributed game start kit to player {} with hero {}", player.getName(), hero.slug());
    }

    private void applyKitItems(@NotNull Player player, @NotNull Kit kit) {
        PlayerInventory inventory = player.getInventory();

        for (Map.Entry<Integer, KitItem> entry : kit.items().entrySet()) {
            int slot = entry.getKey();
            KitItem kitItem = entry.getValue();

            ItemStack item = kitItem.itemProvider().getItem();

            this.kitItemIdentityService.markAsKitItem(item, kit.id());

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

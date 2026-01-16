package com.goneworlds.core.daemon.kit.identity;

import com.goneworlds.core.daemon.kit.KitItem;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;

@Singleton
public class KitItemIdentityService {
    private final NamespacedKey kitItemKey;

    @Inject
    public KitItemIdentityService(Plugin plugin) {
        this.kitItemKey = new NamespacedKey(plugin, "kit_item");
    }

    public void markAsKitItem(@NotNull ItemStack item, @NotNull String kitItemId) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return;
        }

        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        pdc.set(this.kitItemKey, PersistentDataType.STRING, kitItemId);
        item.setItemMeta(meta);
    }

    public boolean isKitItem(@NotNull ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return false;
        }

        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        return pdc.has(this.kitItemKey, PersistentDataType.STRING);
    }

    public @NotNull Optional<KitItem> getKitItem(@NotNull GamePlayer gamePlayer, @NotNull ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return Optional.empty();
        }

        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        String kitItemId = pdc.get(this.kitItemKey, PersistentDataType.STRING);
        if (kitItemId == null) {
            return Optional.empty();
        }

        for (Map.Entry<Integer, KitItem> entry : gamePlayer.hero().kit().items().entrySet()) {
            KitItem kitItem = entry.getValue();
            if (kitItem.id().equals(kitItemId)) {
                return Optional.of(kitItem);
            }
        }

        return Optional.empty();
    }
}

package com.goneworlds.core.daemon.kit.identity;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

@Singleton
public class KitItemIdentityService {
    private final NamespacedKey kitItemKey;
    private final NamespacedKey droppableKey;
    private final NamespacedKey abilityIdKey;

    @Inject
    public KitItemIdentityService(Plugin plugin) {
        this.kitItemKey = new NamespacedKey(plugin, "kit_item");
        this.droppableKey = new NamespacedKey(plugin, "droppable");
        this.abilityIdKey = new NamespacedKey(plugin, "ability_id");
    }

    public void markAsKitItem(@NotNull ItemStack item, @NotNull String kitItemId, boolean droppable) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;

        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        pdc.set(this.kitItemKey, PersistentDataType.STRING, kitItemId);
        pdc.set(this.droppableKey, PersistentDataType.BYTE, (byte) (droppable ? 1 : 0));
        item.setItemMeta(meta);
    }

    public void markAsAbilityItem(@NotNull ItemStack item, @NotNull String abilityId) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;

        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        pdc.set(this.abilityIdKey, PersistentDataType.STRING, abilityId);
        item.setItemMeta(meta);
    }

    public @NotNull Optional<String> getAbilityId(@NotNull ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return Optional.empty();

        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        return Optional.ofNullable(pdc.get(this.abilityIdKey, PersistentDataType.STRING));
    }

    public boolean isKitItem(@NotNull ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return false;

        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        return pdc.has(this.kitItemKey, PersistentDataType.STRING);
    }

    public boolean isDroppable(@NotNull ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return true;

        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        Byte droppable = pdc.get(this.droppableKey, PersistentDataType.BYTE);
        return droppable == null || droppable == 1;
    }
}

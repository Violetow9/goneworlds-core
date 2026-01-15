package com.goneworlds.core.daemon.kit.provider;

import com.goneworlds.core.daemon.kit.KitItemProvider;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class MaterialKitItemProvider implements KitItemProvider {
    private final Material material;
    private final Component displayName;
    private final List<Component> lore;
    private final boolean unbreakable;

    public MaterialKitItemProvider(
            @NotNull Material material,
            @Nullable Component displayName,
            @Nullable List<Component> lore,
            boolean unbreakable
    ) {
        this.material = material;
        this.displayName = displayName;
        this.lore = lore;
        this.unbreakable = unbreakable;
    }

    public static MaterialKitItemProvider fromConfig(
            @NotNull String materialName,
            @Nullable String displayName,
            @Nullable List<String> lore,
            boolean unbreakable
    ) {
        Material material = Material.valueOf(materialName.toUpperCase());
        MiniMessage miniMessage = MiniMessage.miniMessage();

        Component nameComponent = displayName != null
                ? miniMessage.deserialize(displayName)
                : null;

        List<Component> loreComponents = lore != null
                ? lore.stream().map(miniMessage::deserialize).toList()
                : null;

        return new MaterialKitItemProvider(material, nameComponent, loreComponents, unbreakable);
    }

    @Override
    public @NotNull ItemStack getItem() {
        ItemStack itemStack = new ItemStack(this.material);
        ItemMeta meta = itemStack.getItemMeta();

        if (this.displayName != null) {
            meta.displayName(this.displayName);
        }

        if (this.lore != null && !this.lore.isEmpty()) {
            meta.lore(this.lore);
        }

        meta.setUnbreakable(this.unbreakable);
        itemStack.setItemMeta(meta);

        return itemStack;
    }
}

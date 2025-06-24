package com.goneworlds.core.agora.hero;

import com.goneworlds.proto.astraeus.hero.ListHeroesResponse;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroMapper {

    public @NotNull Hero fromProto(@NotNull ListHeroesResponse.Hero proto) {
        ItemStack itemStack = new ItemStack(Material.valueOf(proto.getIcon()));
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text(proto.getName(), NamedTextColor.WHITE));
        itemStack.setItemMeta(itemMeta);

        return new Hero(proto.getId(), proto.getName(), itemStack);
    }
}

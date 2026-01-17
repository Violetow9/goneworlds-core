package com.goneworlds.agora.hero;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroMapper {

    public @NotNull Hero fromProto(@NotNull com.goneworlds.proto.hero.Hero proto) {
        ItemStack itemStack = new ItemStack(Material.valueOf(proto.getIcon()));
        itemStack.editMeta(itemMeta ->
                itemMeta.customName(Component.text(proto.getName(), NamedTextColor.WHITE)));
        return new Hero(proto.getSlug(), proto.getName(), itemStack);
    }
}

package com.goneworlds.core.daemon.kit;

import com.goneworlds.core.daemon.kit.provider.MaterialKitItemProvider;
import com.google.inject.Provider;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;

import java.util.List;

public class PickaxeKitItemProvider implements Provider<KitItem> {

    @Override
    public KitItem get() {
        return new KitItem(
                "pickaxe",
                new MaterialKitItemProvider(
                        Material.DIAMOND_PICKAXE,
                        Component.text("Pickaxe", NamedTextColor.GOLD),
                        List.of(Component.text("A sturdy pickaxe for mining.", NamedTextColor.WHITE)),
                        true
                ),
                new NoKitItemActionHandler()
        );
    }
}

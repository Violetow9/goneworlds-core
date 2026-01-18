package com.goneworlds.core.daemon.heroes.brim;

import com.goneworlds.core.daemon.ability.AbilityKitItemActionHandler;
import com.goneworlds.core.daemon.kit.KitItem;
import com.goneworlds.core.daemon.kit.provider.MaterialKitItemProvider;
import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;

import java.util.List;

@Singleton
public class BrimChainKitItemProvider implements Provider<KitItem> {
    private final AbilityKitItemActionHandler abilityKitItemActionHandler;

    @Inject
    public BrimChainKitItemProvider(AbilityKitItemActionHandler abilityKitItemActionHandler) {
        this.abilityKitItemActionHandler = abilityKitItemActionHandler;
    }

    @Override
    public KitItem get() {
        return new KitItem(
                "brim_chain",
                new MaterialKitItemProvider(
                        Material.FISHING_ROD,
                        Component.text("Chain", NamedTextColor.YELLOW),
                        List.of(Component.text(".", NamedTextColor.WHITE)),
                        true
                ),
                this.abilityKitItemActionHandler
        );
    }
}

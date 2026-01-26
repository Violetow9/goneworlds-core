package com.goneworlds.core.daemon.heroes.blaze;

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
public class BlazeTotemKitItemProvider implements Provider<KitItem> {
    private final AbilityKitItemActionHandler abilityKitItemActionHandler;

    @Inject
    public BlazeTotemKitItemProvider(AbilityKitItemActionHandler abilityKitItemActionHandler) {
        this.abilityKitItemActionHandler = abilityKitItemActionHandler;
    }

    @Override
    public KitItem get() {
        return new KitItem(
                "amir_totem_of_totems",
                new MaterialKitItemProvider(
                        Material.TOTEM_OF_UNDYING,
                        Component.text("Totem of totems", NamedTextColor.YELLOW),
                        List.of(Component.text("A totem that totems all totems.", NamedTextColor.WHITE)),
                        true
                ),
                this.abilityKitItemActionHandler
        );
    }
}

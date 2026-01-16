package com.goneworlds.core.daemon.heroes.amir;

import com.goneworlds.core.daemon.ability.AbilityKitItemActionHandler;
import com.goneworlds.core.daemon.ability.AbilityService;
import com.goneworlds.core.daemon.ability.cooldown.CooldownService;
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
public class AmirTotemKitItemProvider implements Provider<KitItem> {
    private final AbilityService abilityService;
    private final CooldownService cooldownService;

    @Inject
    public AmirTotemKitItemProvider(AbilityService abilityService, CooldownService cooldownService) {
        this.abilityService = abilityService;
        this.cooldownService = cooldownService;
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
                new AbilityKitItemActionHandler(this.abilityService, this.cooldownService)
        );
    }
}

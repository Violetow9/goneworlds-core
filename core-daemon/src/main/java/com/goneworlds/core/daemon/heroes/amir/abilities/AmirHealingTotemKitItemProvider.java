package com.goneworlds.core.daemon.heroes.amir.abilities;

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
public class AmirHealingTotemKitItemProvider implements Provider<KitItem> {
    private final AbilityService abilityService;
    private final CooldownService cooldownService;

    @Inject
    public AmirHealingTotemKitItemProvider(AbilityService abilityService, CooldownService cooldownService) {
        this.abilityService = abilityService;
        this.cooldownService = cooldownService;
    }

    @Override
    public KitItem get() {
        return new KitItem(
                "amir_healing_totem",
                new MaterialKitItemProvider(
                        Material.PAPER,
                        Component.text("Healing Totem", NamedTextColor.YELLOW),
                        List.of(Component.text("A totem that heals allies nearby.", NamedTextColor.WHITE)),
                        true
                ),
                new AbilityKitItemActionHandler(this.abilityService, this.cooldownService)
        );
    }
}

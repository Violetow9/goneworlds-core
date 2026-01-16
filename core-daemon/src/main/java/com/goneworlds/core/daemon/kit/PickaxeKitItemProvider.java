package com.goneworlds.core.daemon.kit;

import com.goneworlds.core.daemon.ability.AbilityKitItemActionHandler;
import com.goneworlds.core.daemon.ability.AbilityService;
import com.goneworlds.core.daemon.ability.cooldown.CooldownService;
import com.goneworlds.core.daemon.kit.provider.MaterialKitItemProvider;
import com.google.inject.Inject;
import com.google.inject.Provider;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;

import java.util.List;

public class PickaxeKitItemProvider implements Provider<KitItem> {
    private final AbilityService abilityService;
    private final CooldownService cooldownService;

    @Inject
    public PickaxeKitItemProvider(AbilityService abilityService, CooldownService cooldownService) {
        this.abilityService = abilityService;
        this.cooldownService = cooldownService;
    }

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
                new AbilityKitItemActionHandler(this.abilityService, this.cooldownService)
        );
    }
}

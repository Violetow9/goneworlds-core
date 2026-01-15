package com.goneworlds.core.daemon.kit;

import com.goneworlds.core.daemon.kit.config.KitArmorConfig;
import com.goneworlds.core.daemon.kit.config.KitDefinitionConfig;
import com.goneworlds.core.daemon.kit.config.KitItemConfig;
import com.goneworlds.core.daemon.kit.provider.MaterialKitItemProvider;
import org.bukkit.Material;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KitFactory {

    public @NotNull Kit fromConfig(@NotNull KitDefinitionConfig config) {
        Map<Integer, KitItem> items = new HashMap<>();

        for (Map.Entry<String, KitItemConfig> entry : config.items().entrySet()) {
            int slot = Integer.parseInt(entry.getKey());
            KitItemConfig itemConfig = entry.getValue();

            KitItemProvider provider = MaterialKitItemProvider.fromConfig(
                    itemConfig.material(),
                    itemConfig.displayName(),
                    itemConfig.lore(),
                    itemConfig.unbreakable()
            );

            KitItem kitItem = new KitItem(
                    provider,
                    itemConfig.droppable(),
                    itemConfig.abilityId()
            );

            items.put(slot, kitItem);
        }

        List<KitArmorSlot> armorSlots = new ArrayList<>();
        for (KitArmorConfig armorConfig : config.armor()) {
            KitArmorSlot.ArmorType armorType = KitArmorSlot.ArmorType.valueOf(armorConfig.slot().toUpperCase());
            Material material = Material.valueOf(armorConfig.material().toUpperCase());

            KitItemProvider armorProvider = new MaterialKitItemProvider(material, null, null, false);
            armorSlots.add(new KitArmorSlot(armorType, armorProvider));
        }

        return new Kit(config.id(), items, armorSlots);
    }
}

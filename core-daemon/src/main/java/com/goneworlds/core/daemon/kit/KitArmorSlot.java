package com.goneworlds.core.daemon.kit;

import org.jetbrains.annotations.NotNull;

public record KitArmorSlot(
        @NotNull ArmorType type,
        @NotNull KitItemProvider itemProvider
) {

    public enum ArmorType {
        HELMET,
        CHESTPLATE,
        LEGGINGS,
        BOOTS
    }
}

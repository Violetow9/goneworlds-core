package com.goneworlds.core.daemon.kit;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public record Kit(
        @NotNull String id,
        @NotNull Map<Integer, KitItem> items,
        @NotNull List<KitArmorSlot> armor
) {
}

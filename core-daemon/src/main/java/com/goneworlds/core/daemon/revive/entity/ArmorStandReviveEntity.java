package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import org.bukkit.entity.ArmorStand;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public record ArmorStandReviveEntity(
        @NotNull ArmorStand armorStand,
        @NotNull ReviveArea area
) implements ReviveEntity {

    @Override
    public @NotNull UUID getId() {
        return this.armorStand.getUniqueId();
    }

    @Override
    public @NotNull ReviveArea getArea() {
        return this.area;
    }

    @Override
    public void remove() {
        this.armorStand.remove();
    }
}
